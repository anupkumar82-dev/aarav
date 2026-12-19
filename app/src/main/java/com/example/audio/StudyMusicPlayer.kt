package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

enum class MusicTrack(val id: String, val title: String, val subtitle: String) {
    CALM_KEYS("calm_keys", "Calm Keys", "Warm mellow chord progression"),
    FOCUS_PAD("focus_pad", "Focus Pad", "Soft atmospheric study drone"),
    MORNING_CHIMES("soft_chimes", "Morning Chimes", "Gentle pentatonic notes for reading");

    companion object {
        fun fromId(id: String): MusicTrack = entries.firstOrNull { it.id == id } ?: CALM_KEYS
    }
}

/**
 * 100% offline procedural ambient music engine using AudioTrack.
 * Generates soft harmonic study music with zero network requests or external files.
 */
class StudyMusicPlayer {
    private val sampleRate = 22050
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var playbackJob: Job? = null
    private var audioTrack: AudioTrack? = null

    @Volatile
    private var volume: Float = 0.35f

    @Volatile
    private var activeTrack: MusicTrack = MusicTrack.CALM_KEYS

    fun start(track: MusicTrack, level: Float) {
        activeTrack = track
        volume = level.coerceIn(0f, 1f)
        if (playbackJob?.isActive == true) {
            return
        }
        playbackJob = scope.launch {
            val minBuffer = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            ).coerceAtLeast(sampleRate / 2)

            val trackOut = try {
                AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(minBuffer * 2)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()
            } catch (_: Exception) {
                return@launch
            }

            audioTrack = trackOut
            try {
                trackOut.play()
            } catch (_: Exception) {
                releaseTrack(trackOut)
                return@launch
            }

            val chunkSamples = 2048
            val pcm = ShortArray(chunkSamples)
            var frameIndex = 0L

            try {
                while (isActive) {
                    val v = volume
                    val tMode = activeTrack
                    for (i in 0 until chunkSamples) {
                        val t = frameIndex.toDouble() / sampleRate.toDouble()
                        val raw = when (tMode) {
                            MusicTrack.CALM_KEYS -> renderCalmKeys(t)
                            MusicTrack.FOCUS_PAD -> renderFocusPad(t)
                            MusicTrack.MORNING_CHIMES -> renderMorningChimes(t)
                        }
                        val scaled = (raw * v * 0.65 * Short.MAX_VALUE)
                            .toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                        pcm[i] = scaled.toShort()
                        frameIndex++
                    }
                    val written = trackOut.write(pcm, 0, pcm.size)
                    if (written < 0) break
                }
            } catch (_: Exception) {
                // Gracefully stop if audio output becomes unavailable
            } finally {
                releaseTrack(trackOut)
            }
        }
    }

    fun setTrack(track: MusicTrack) {
        activeTrack = track
    }

    fun setVolume(level: Float) {
        volume = level.coerceIn(0f, 1f)
    }

    fun stop() {
        playbackJob?.cancel()
        playbackJob = null
    }

    fun release() {
        stop()
        audioTrack?.let { releaseTrack(it) }
        audioTrack = null
    }

    private fun releaseTrack(track: AudioTrack) {
        try {
            if (track.playState == AudioTrack.PLAYSTATE_PLAYING) {
                track.pause()
                track.flush()
            }
            track.stop()
        } catch (_: Exception) {
        }
        try {
            track.release()
        } catch (_: Exception) {
        }
    }

    // Soft electric-piano chord progression: Fmaj7 -> Dm7 -> Bbmaj7 -> C6 (4s per chord = 16s loop)
    private val keysChords = arrayOf(
        doubleArrayOf(174.61, 220.00, 261.63, 329.63), // Fmaj7
        doubleArrayOf(146.83, 220.00, 261.63, 349.23), // Dm7
        doubleArrayOf(233.08, 293.66, 349.23, 440.00), // Bbmaj7
        doubleArrayOf(196.00, 261.63, 329.63, 440.00)  // C6/G
    )

    private fun renderCalmKeys(t: Double): Double {
        val barLen = 4.0
        val barIdx = ((t / barLen).toInt()) % keysChords.size
        val local = t % barLen
        val chord = keysChords[barIdx]

        var sum = 0.0
        for (i in chord.indices) {
            val onset = i * 0.28
            if (local >= onset) {
                val age = local - onset
                val attack = (age / 0.06).coerceAtMost(1.0)
                val decay = exp(-age * 0.65)
                val f = chord[i]
                val tone = sin(2.0 * PI * f * age) + 0.18 * sin(2.0 * PI * f * 2.0 * age) * exp(-age * 1.8)
                sum += tone * attack * decay
            }
        }
        return (sum / 3.4).coerceIn(-1.0, 1.0)
    }

    // Lush atmospheric pad: Cmaj9 -> Am9 -> Fmaj7 -> G6 (5s per chord = 20s loop)
    private val padChords = arrayOf(
        doubleArrayOf(130.81, 196.00, 246.94, 293.66), // Cmaj9
        doubleArrayOf(110.00, 164.81, 246.94, 261.63), // Am9
        doubleArrayOf(174.61, 220.00, 261.63, 329.63), // Fmaj7
        doubleArrayOf(196.00, 246.94, 293.66, 329.63)  // G6
    )

    private fun renderFocusPad(t: Double): Double {
        val barLen = 5.0
        val barIdx = ((t / barLen).toInt()) % padChords.size
        val local = t % barLen
        val env = sin((local / barLen) * PI)
        val chord = padChords[barIdx]

        var sum = 0.0
        for (i in chord.indices) {
            val f = chord[i]
            val detune = 0.25 * sin(2.0 * PI * 0.18 * t + i)
            sum += sin(2.0 * PI * (f + detune) * t)
        }
        val shimmer = 0.12 * sin(2.0 * PI * (chord[2] * 2.0) * t) * (0.5 + 0.5 * sin(2.0 * PI * 0.1 * t))
        return ((sum / 4.2 + shimmer) * env).coerceIn(-1.0, 1.0)
    }

    // Gentle pentatonic chimes over a whisper-soft warm C drone
    private val chimeNotes = doubleArrayOf(523.25, 659.25, 587.33, 783.99, 659.25, 880.00, 587.33, 523.25)

    private fun renderMorningChimes(t: Double): Double {
        val stepLen = 2.0
        val idx = ((t / stepLen).toInt()) % chimeNotes.size
        val age = t % stepLen
        val f = chimeNotes[idx]
        val attack = (age / 0.025).coerceAtMost(1.0)
        val decay = exp(-age * 1.65)
        val bell = sin(2.0 * PI * f * age) + 0.22 * sin(2.0 * PI * f * 3.0 * age) * exp(-age * 4.5)
        val drone = 0.16 * sin(2.0 * PI * 130.81 * t) + 0.10 * sin(2.0 * PI * 196.00 * t)
        return (bell * attack * decay * 0.55 + drone).coerceIn(-1.0, 1.0)
    }
}
