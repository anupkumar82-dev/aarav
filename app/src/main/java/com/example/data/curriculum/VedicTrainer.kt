package com.example.data.curriculum

import com.example.data.model.VedicPracticeProblem
import kotlin.random.Random

object VedicTrainer {

    fun generateProblem(sutraId: String): VedicPracticeProblem {
        return when (sutraId) {
            "ekadhikena" -> {
                val n = Random.nextInt(2, 13)
                val num = n * 10 + 5
                val left = n * (n + 1)
                VedicPracticeProblem(
                    sutraId = sutraId,
                    sutraName = "Ekadhikena Purvena",
                    expression = "$num² = ?",
                    answer = num * num,
                    shortcutRule = "(n5)² = [n × (n + 1)] | 25",
                    steps = listOf(
                        "Prefix n = $n",
                        "Multiply $n × ${n + 1} = $left",
                        "Append 25 → $left" + "25"
                    )
                )
            }
            "nikhilam" -> {
                val d1 = Random.nextInt(1, 10)
                val d2 = Random.nextInt(1, 10)
                val a = 100 - d1
                val b = 100 - d2
                val left = a - d2
                val right = d1 * d2
                val rightStr = right.toString().padStart(2, '0')
                VedicPracticeProblem(
                    sutraId = sutraId,
                    sutraName = "Nikhilam (Base 100)",
                    expression = "$a × $b = ?",
                    answer = a * b,
                    shortcutRule = "Cross-subtract deviation | Multiply deviations (2 digits)",
                    steps = listOf(
                        "$a is -$d1 below 100; $b is -$d2 below 100",
                        "Left: $a - $d2 = $left",
                        "Right: $d1 × $d2 = $rightStr",
                        "Combine → $left$rightStr"
                    )
                )
            }
            "eleven" -> {
                val a = Random.nextInt(2, 10)
                val b = Random.nextInt(1, 10)
                val num = a * 10 + b
                val mid = a + b
                val steps = if (mid < 10) {
                    listOf(
                        "Split digits: $a | _ | $b",
                        "Middle sum: $a + $b = $mid",
                        "Combine → $a$mid$b"
                    )
                } else {
                    listOf(
                        "Split digits: $a | ($a+$b=$mid) | $b",
                        "Write ${mid % 10} in the middle, carry 1 left",
                        "Combine → ${a + 1}${mid % 10}$b"
                    )
                }
                VedicPracticeProblem(
                    sutraId = sutraId,
                    sutraName = "Instant ×11",
                    expression = "$num × 11 = ?",
                    answer = num * 11,
                    shortcutRule = "AB × 11 = A | (A + B) | B",
                    steps = steps
                )
            }
            "nines" -> {
                val num = Random.nextInt(12, 99)
                val left = num - 1
                val right = 99 - left
                val rightStr = right.toString().padStart(2, '0')
                VedicPracticeProblem(
                    sutraId = sutraId,
                    sutraName = "Ekanyunena (×99)",
                    expression = "$num × 99 = ?",
                    answer = num * 99,
                    shortcutRule = "N × 99 = (N − 1) | (99 − (N − 1))",
                    steps = listOf(
                        "Left part: $num − 1 = $left",
                        "Right complement: 99 − $left = $rightStr",
                        "Combine → $left$rightStr"
                    )
                )
            }
            else -> {
                val a = Random.nextInt(1, 5)
                val b = Random.nextInt(1, 6)
                val c = Random.nextInt(1, 5)
                val d = Random.nextInt(1, 6)
                val n1 = a * 10 + b
                val n2 = c * 10 + d
                val right = b * d
                val carry1 = right / 10
                val midRaw = a * d + b * c
                val mid = midRaw + carry1
                val carry2 = mid / 10
                val left = a * c + carry2
                VedicPracticeProblem(
                    sutraId = "urdhva",
                    sutraName = "Urdhva-Tiryagbhyam",
                    expression = "$n1 × $n2 = ?",
                    answer = n1 * n2,
                    shortcutRule = "I-X-I: (A×C) | (A×D + B×C) | (B×D)",
                    steps = listOf(
                        "Right: $b × $d = $right (write ${right % 10}, carry $carry1)",
                        "Cross: ($a×$d + $b×$c) + $carry1 = $mid (write ${mid % 10}, carry $carry2)",
                        "Left: $a × $c + $carry2 = $left",
                        "Combine → ${n1 * n2}"
                    )
                )
            }
        }
    }
}
