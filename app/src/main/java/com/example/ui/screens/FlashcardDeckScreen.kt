package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.LanguageCurriculum
import com.example.data.model.FlashcardItem
import com.example.data.model.LanguageCourse
import com.example.ui.components.SlimProgressBar
import com.example.ui.components.TrackBadgeChip
import com.example.ui.components.rememberSpeechController
import com.example.ui.theme.EducatorTheme
import com.example.ui.theme.LoraFontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashcardDeckScreen(
    languageCode: String,
    onRateCard: (cardId: String, languageCode: String, rating: Int) -> Unit,
    onStartLanguageQuiz: (LanguageCourse) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val course = remember(languageCode) { LanguageCurriculum.getCourse(languageCode) }
    val queue = remember(languageCode) { mutableStateListOf<FlashcardItem>().apply { addAll(course.cards) } }
    var reviewedCount by remember { mutableIntStateOf(0) }
    var masteredThisSession by remember { mutableIntStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }
    val speech = rememberSpeechController()

    val currentCard = queue.firstOrNull()
    val totalGoal = course.cards.size
    val progress = (reviewedCount.toFloat() / totalGoal.coerceAtLeast(1)).coerceIn(0f, 1f)

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = androidx.compose.foundation.layout.WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                windowInsets = androidx.compose.foundation.layout.WindowInsets(0, 0, 0, 0),
                title = {
                    Column {
                        Text(
                            text = "${course.name} Flashcards",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "${queue.size} remaining • ${course.nativeName}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("flashcards_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 560.dp)
                    .padding(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                SlimProgressBar(
                    progress = progress,
                    color = EducatorTheme.colors.languageAccent,
                    height = 8.dp
                )

                if (currentCard == null) {
                    // Completion Celebration
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Surface(
                            shape = MaterialTheme.shapes.extraLarge,
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(28.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = EducatorTheme.colors.languageContainer,
                                    modifier = Modifier.size(64.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            tint = EducatorTheme.colors.languageAccent,
                                            modifier = Modifier.size(32.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = "Deck Complete!",
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "You reviewed $reviewedCount cards and locked in $masteredThisSession words in ${course.name}.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Button(
                                    onClick = { onStartLanguageQuiz(course) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = EducatorTheme.colors.languageAccent
                                    ),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("deck_complete_quiz_button")
                                ) {
                                    Icon(Icons.Rounded.Quiz, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Test Yourself with Quiz")
                                }
                                OutlinedButton(
                                    onClick = {
                                        queue.addAll(course.cards)
                                        reviewedCount = 0
                                        masteredThisSession = 0
                                        isFlipped = false
                                    },
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Icon(Icons.Rounded.Replay, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Review Deck Again")
                                }
                            }
                        }
                    }
                } else {
                    // 3D Flip Card
                    val density = LocalDensity.current.density
                    val rotation by animateFloatAsState(
                        targetValue = if (isFlipped) 180f else 0f,
                        animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing),
                        label = "card_flip"
                    )

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Surface(
                            shape = MaterialTheme.shapes.extraLarge,
                            color = if (rotation <= 90f) {
                                MaterialTheme.colorScheme.surface
                            } else {
                                EducatorTheme.colors.languageContainer
                            },
                            border = BorderStroke(
                                1.5.dp,
                                if (rotation <= 90f) {
                                    MaterialTheme.colorScheme.outlineVariant
                                } else {
                                    EducatorTheme.colors.languageAccent.copy(alpha = 0.35f)
                                }
                            ),
                            tonalElevation = 4.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(390.dp)
                                .graphicsLayer {
                                    rotationY = rotation
                                    cameraDistance = 12f * density
                                }
                                .clip(MaterialTheme.shapes.extraLarge)
                                .clickable { isFlipped = !isFlipped }
                                .testTag("interactive_flashcard")
                        ) {
                            if (rotation <= 90f) {
                                // Front Side
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        TrackBadgeChip(
                                            text = currentCard.partOfSpeech,
                                            accent = EducatorTheme.colors.languageAccent,
                                            container = EducatorTheme.colors.languageContainer
                                        )
                                        IconButton(
                                            onClick = { speech.speak(currentCard.frontWord, course.ttsLocaleTag) }
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.VolumeUp,
                                                contentDescription = "Listen",
                                                tint = EducatorTheme.colors.languageAccent
                                            )
                                        }
                                    }

                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = currentCard.frontWord,
                                            fontFamily = LoraFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 44.sp,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center
                                        )
                                        Text(
                                            text = currentCard.transliteration,
                                            style = MaterialTheme.typography.titleLarge,
                                            color = EducatorTheme.colors.languageAccent
                                        )
                                        Text(
                                            text = "/ ${currentCard.pronunciationGuide} /",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.TouchApp,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "Tap card to reveal meaning",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            } else {
                                // Back Side (counter-flipped horizontally so text reads properly!)
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .graphicsLayer { rotationY = 180f }
                                        .padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        TrackBadgeChip(
                                            text = "MEANING",
                                            accent = EducatorTheme.colors.languageAccent,
                                            container = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
                                        )
                                        IconButton(
                                            onClick = { speech.speak(currentCard.exampleNative, course.ttsLocaleTag) }
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.VolumeUp,
                                                contentDescription = "Hear example sentence",
                                                tint = EducatorTheme.colors.languageAccent
                                            )
                                        }
                                    }

                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Text(
                                            text = currentCard.meaning,
                                            fontFamily = LoraFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 28.sp,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center
                                        )
                                        Surface(
                                            shape = MaterialTheme.shapes.medium,
                                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(14.dp),
                                                verticalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Text(
                                                    text = currentCard.exampleNative,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = currentCard.exampleMeaning,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    fontStyle = FontStyle.Italic,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                        if (currentCard.culturalNote.isNotEmpty()) {
                                            Text(
                                                text = currentCard.culturalNote,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }

                                    Text(
                                        text = "Rate how well you knew this word",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = EducatorTheme.colors.languageAccent
                                    )
                                }
                            }
                        }
                    }

                    // Rating Controls
                    AnimatedVisibility(visible = isFlipped) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            RatingButton(
                                label = "Again",
                                sub = "Requeue",
                                bg = EducatorTheme.colors.errorContainerSoft,
                                fg = EducatorTheme.colors.onErrorContainerSoft,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("rate_again_button")
                            ) {
                                onRateCard(currentCard.id, course.code, 0)
                                val card = queue.removeAt(0)
                                queue.add(card) // practice again in this session
                                isFlipped = false
                            }
                            RatingButton(
                                label = "Hard",
                                sub = "+1 XP",
                                bg = EducatorTheme.colors.vedicContainer,
                                fg = EducatorTheme.colors.vedicAccent,
                                modifier = Modifier.weight(1f)
                            ) {
                                onRateCard(currentCard.id, course.code, 1)
                                queue.removeAt(0)
                                reviewedCount++
                                isFlipped = false
                            }
                            RatingButton(
                                label = "Good",
                                sub = "+4 XP",
                                bg = MaterialTheme.colorScheme.primaryContainer,
                                fg = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("rate_good_button")
                            ) {
                                onRateCard(currentCard.id, course.code, 2)
                                queue.removeAt(0)
                                reviewedCount++
                                masteredThisSession++
                                isFlipped = false
                            }
                            RatingButton(
                                label = "Easy",
                                sub = "Mastered",
                                bg = EducatorTheme.colors.successContainer,
                                fg = EducatorTheme.colors.onSuccessContainer,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("rate_mastered_button")
                            ) {
                                onRateCard(currentCard.id, course.code, 3)
                                queue.removeAt(0)
                                reviewedCount++
                                masteredThisSession++
                                isFlipped = false
                            }
                        }
                    }

                    if (!isFlipped) {
                        Button(
                            onClick = { isFlipped = true },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = EducatorTheme.colors.languageAccent
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("flip_flashcard_button")
                        ) {
                            Text("Show Answer", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RatingButton(
    label: String,
    sub: String,
    bg: Color,
    fg: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = bg,
        modifier = modifier
            .height(56.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = fg
            )
            Text(
                text = sub,
                style = MaterialTheme.typography.labelSmall,
                color = fg.copy(alpha = 0.8f)
            )
        }
    }
}
