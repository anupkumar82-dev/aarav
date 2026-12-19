package com.example.data.curriculum

import com.example.data.model.ConceptLesson
import com.example.data.model.QuizQuestion
import com.example.data.model.ReadingSection
import com.example.data.model.StudyTrack

object StudyCurriculum {

    val lessons: List<ConceptLesson> = listOf(
        // ==================== VEDIC MATHS ====================
        ConceptLesson(
            id = "vedic_ekadhikena",
            track = StudyTrack.VEDIC_MATHS,
            badge = "Sutra 1",
            title = "Ekadhikena Purvena",
            subtitle = "Square any number ending in 5 in under 2 seconds",
            readMinutes = 4,
            difficulty = "Beginner",
            vedicSutraId = "ekadhikena",
            whyItMatters = "Traditional multiplication takes 3 lines to compute 75². With this single Vedic sutra meaning 'By one more than the previous one', you solve it mentally in a blink.",
            sections = listOf(
                ReadingSection(
                    heading = "The Golden Formula",
                    body = "When squaring a number of the form (n5), split it into the leading part (n) and the trailing digit (5). Your final answer always ends in 25!",
                    workedSteps = listOf(
                        "Step 1: Take the prefix digit(s) 'n'.",
                        "Step 2: Multiply n by (n + 1).",
                        "Step 3: Append 25 directly to the right."
                    ),
                    highlightBox = "(n5)² = [ n × (n + 1) ] | 25"
                ),
                ReadingSection(
                    heading = "Worked Examples",
                    body = "Try reading these from left to right and notice how zero carrying is ever required.",
                    workedSteps = listOf(
                        "25²  →  2 × 3 = 6   | 25  →  625",
                        "65²  →  6 × 7 = 42  | 25  →  4,225",
                        "95²  →  9 × 10 = 90 | 25  →  9,025",
                        "115² →  11 × 12 = 132 | 25 → 13,225"
                    )
                )
            ),
            keyTakeaways = listOf(
                "Works for 2-digit, 3-digit, and larger numbers ending in 5.",
                "Bonus: Also multiplies two numbers with the same prefix whose last digits add to 10 (e.g., 43 × 47 = 2021)."
            ),
            keyTerms = listOf(
                "Ekadhikena" to "By one more than",
                "Purvena" to "The previous digit or prefix"
            ),
            quizQuestions = listOf(
                QuizQuestion("ve1_q1", "Using Ekadhikena Purvena, what is 45²?", "4 × 5 | 25", listOf("1,625", "2,025", "2,525", "1,825"), 1, "4 × (4 + 1) = 20, followed by 25 gives 2,025."),
                QuizQuestion("ve1_q2", "What is 85² mentally?", null, listOf("6,425", "7,025", "7,225", "8,125"), 2, "8 × 9 = 72, append 25 → 7,225."),
                QuizQuestion("ve1_q3", "Find 105² quickly.", null, listOf("10,025", "11,025", "11,225", "10,525"), 1, "10 × 11 = 110, append 25 → 11,025."),
                QuizQuestion("ve1_q4", "Bonus rule: What is 32 × 38?", "Same prefix 3, ones sum to 10", listOf("1,216", "1,116", "1,226", "1,016"), 0, "Left: 3 × 4 = 12. Right: 2 × 8 = 16 → 1,216.")
            )
        ),
        ConceptLesson(
            id = "vedic_nikhilam",
            track = StudyTrack.VEDIC_MATHS,
            badge = "Sutra 2",
            title = "Nikhilam Multiplication",
            subtitle = "All from 9 and the last from 10 — numbers near 100",
            readMinutes = 5,
            difficulty = "Intermediate",
            vedicSutraId = "nikhilam",
            whyItMatters = "Multiplying 98 × 96 the school way looks intimidating. Near base 100, the deviations are just -2 and -4, turning hard multiplication into tiny single-digit math!",
            sections = listOf(
                ReadingSection(
                    heading = "Deviation From Base 100",
                    body = "Find how far each number is below 100. Keep two digits on the right side because 100 has two zeros.",
                    workedSteps = listOf(
                        "98 → deviation is -02",
                        "96 → deviation is -04",
                        "Left part (cross-subtract): 98 - 4 = 94 (same as 96 - 2)",
                        "Right part (multiply deviations): (-2) × (-4) = 08",
                        "Combine: 9408"
                    ),
                    highlightBox = "98 × 96  =  (98 - 4) | (2 × 4)  =  9408"
                ),
                ReadingSection(
                    heading = "Padding With Zero",
                    body = "Because the base is 100 (2 zeros), the right half must ALWAYS occupy 2 digits. So 2 × 4 is written as 08, not 8.",
                    workedSteps = listOf(
                        "99 × 97 → Left: 96, Right: 03 → 9,603",
                        "92 × 95 → Left: 87, Right: 40 → 8,740"
                    )
                )
            ),
            keyTakeaways = listOf(
                "Cross-subtract either pair to verify your left half matches.",
                "Always pad the right half to the exact number of zeros in the base."
            ),
            keyTerms = listOf(
                "Base" to "Power of 10 nearest to the numbers (10, 100, 1000)",
                "Deviation" to "Difference between the number and the base"
            ),
            quizQuestions = listOf(
                QuizQuestion("ve2_q1", "Compute 97 × 96 using Base 100.", "Deviations: -3 and -4", listOf("9,312", "9,212", "9,412", "9,307"), 0, "Left: 97 - 4 = 93. Right: 3 × 4 = 12 → 9,312."),
                QuizQuestion("ve2_q2", "Compute 99 × 92 using Nikhilam.", null, listOf("9,180", "9,108", "9,018", "9,208"), 1, "Left: 92 - 1 = 91. Right: 1 × 8 = 08 → 9,108."),
                QuizQuestion("ve2_q3", "What is 89 × 98?", "Deviations: -11 and -2", listOf("8,722", "8,622", "8,822", "8,712"), 0, "Left: 89 - 2 = 87. Right: 11 × 2 = 22 → 8,722.")
            )
        ),
        ConceptLesson(
            id = "vedic_urdhva",
            track = StudyTrack.VEDIC_MATHS,
            badge = "Sutra 3",
            title = "Urdhva-Tiryagbhyam",
            subtitle = "Vertically and crosswise for ANY 2-digit product",
            readMinutes = 5,
            difficulty = "Intermediate",
            vedicSutraId = "urdhva",
            whyItMatters = "Unlike special shortcuts, this universal sutra works for every pair of 2-digit numbers on a single line — a favorite among Olympiad speedsters.",
            sections = listOf(
                ReadingSection(
                    heading = "The 3-Step I-X-I Pattern",
                    body = "For multiplying AB × CD, think of three vertical and crosswise strokes moving right-to-left (and carrying any tens digit left).",
                    workedSteps = listOf(
                        "I (Right):  B × D",
                        "X (Cross):  (A × D) + (B × C)",
                        "I (Left):   A × C"
                    ),
                    highlightBox = "23 × 14  →  (2×1) | (2×4 + 3×1) | (3×4)"
                ),
                ReadingSection(
                    heading = "Full Carry Example: 23 × 14",
                    body = "Keep only one digit in the right and middle columns, pushing carries to the left.",
                    workedSteps = listOf(
                        "Right:  3 × 4 = 12   → write 2, carry 1",
                        "Cross:  8 + 3 + 1 = 12 → write 2, carry 1",
                        "Left:   2 × 1 + 1 = 3  → write 3",
                        "Answer: 322"
                    )
                )
            ),
            keyTakeaways = listOf(
                "One-line universal formula: no intermediate rows needed.",
                "Practice carrying smoothly to unlock 3×3 multiplications later."
            ),
            keyTerms = listOf(
                "Urdhva" to "Vertically straight up and down",
                "Tiryagbhyam" to "Crosswise diagonal multiplication"
            ),
            quizQuestions = listOf(
                QuizQuestion("ve3_q1", "Solve 21 × 32 with I-X-I.", null, listOf("662", "672", "652", "682"), 1, "Right: 1×2=2. Cross: 2×2+1×3=7. Left: 2×3=6 → 672."),
                QuizQuestion("ve3_q2", "What is the middle cross-sum of 34 × 21 before carry?", null, listOf("10", "11", "9", "14"), 1, "(3 × 1) + (4 × 2) = 3 + 8 = 11."),
                QuizQuestion("ve3_q3", "Compute 42 × 13.", null, listOf("546", "526", "556", "536"), 0, "Right: 6. Cross: 12+2=14 (4 carry 1). Left: 4+1=5 → 546.")
            )
        ),
        ConceptLesson(
            id = "vedic_eleven",
            track = StudyTrack.VEDIC_MATHS,
            badge = "Sutra 4",
            title = "Instant Multiply by 11",
            subtitle = "Anurupyena sum-in-the-middle trick",
            readMinutes = 3,
            difficulty = "Beginner",
            vedicSutraId = "eleven",
            whyItMatters = "Multiplying any number by 11 never needs multiplication at all — just simple neighbor addition.",
            sections = listOf(
                ReadingSection(
                    heading = "Open, Add, Close",
                    body = "To multiply a 2-digit number AB by 11, split A and B apart and place (A + B) right in the center.",
                    workedSteps = listOf(
                        "43 × 11 → 4 | (4 + 3) | 3 = 473",
                        "52 × 11 → 5 | (5 + 2) | 2 = 572",
                        "With carry: 68 × 11 → 6 | (14) | 8 → carry 1 left → 748"
                    ),
                    highlightBox = "AB × 11  =  A | (A + B) | B"
                )
            ),
            keyTakeaways = listOf(
                "For longer numbers like 342 × 11, add each adjacent pair moving right to left.",
                "If a middle sum is 10 or more, carry 1 to the digit on the left."
            ),
            keyTerms = listOf(
                "Adjacent Sum" to "Sum of two neighboring digits"
            ),
            quizQuestions = listOf(
                QuizQuestion("ve4_q1", "What is 63 × 11?", null, listOf("683", "693", "703", "663"), 1, "6 | (6+3) | 3 = 693."),
                QuizQuestion("ve4_q2", "What is 75 × 11?", "Remember to carry 1!", listOf("725", "815", "825", "7125"), 2, "7 | (12) | 5 → carry 1 to 7 → 825."),
                QuizQuestion("ve4_q3", "Compute 342 × 11.", null, listOf("3,762", "3,662", "3,752", "3,862"), 0, "3 | (3+4) | (4+2) | 2 = 3,762.")
            )
        ),
        ConceptLesson(
            id = "vedic_nines",
            track = StudyTrack.VEDIC_MATHS,
            badge = "Sutra 5",
            title = "Ekanyunena Purvena (×99)",
            subtitle = "Lightning products with 9, 99, and 999",
            readMinutes = 3,
            difficulty = "Beginner",
            vedicSutraId = "nines",
            whyItMatters = "Multiplying 74 × 99 takes 1 second when you replace multiplication with subtraction from 9!",
            sections = listOf(
                ReadingSection(
                    heading = "One Less, Then Complement",
                    body = "When the multiplier has the same number of 9s as the digits of your number:",
                    workedSteps = listOf(
                        "Left part: subtract 1 from the number (47 - 1 = 46).",
                        "Right part: subtract that left part from 99 (99 - 46 = 53).",
                        "Final answer: 4653"
                    ),
                    highlightBox = "47 × 99  =  (47 - 1) | (99 - 46)  =  4,653"
                )
            ),
            keyTakeaways = listOf(
                "Left digits + Right digits always equal 99 (or 999 for 3-digit numbers).",
                "Works effortlessly for 9, 99, 999, and beyond."
            ),
            keyTerms = listOf(
                "Ekanyunena" to "By one less than",
                "Complement" to "What you add to reach 99, 999, etc."
            ),
            quizQuestions = listOf(
                QuizQuestion("ve5_q1", "What is 64 × 99?", null, listOf("6,336", "6,436", "6,326", "6,236"), 0, "Left: 64 - 1 = 63. Right: 99 - 63 = 36 → 6,336."),
                QuizQuestion("ve5_q2", "Find 328 × 999.", null, listOf("327,672", "327,682", "328,672", "326,672"), 0, "Left: 327. Right: 999 - 327 = 672 → 327,672.")
            )
        ),

        // ==================== OLYMPIADS ====================
        ConceptLesson(
            id = "olymp_number_theory",
            track = StudyTrack.OLYMPIAD,
            badge = "IMO Prep",
            title = "Last Digit Cycles & Divisibility",
            subtitle = "Crack huge exponents like 7²⁰²⁵ in 5 seconds",
            readMinutes = 6,
            difficulty = "Intermediate",
            whyItMatters = "Olympiad problems love gigantic powers. You never multiply them out — you spot repeating last-digit patterns (mod 10 cycles)!",
            sections = listOf(
                ReadingSection(
                    heading = "The Power of Cycle Length 4",
                    body = "Watch the units digit of powers of 7:",
                    workedSteps = listOf(
                        "7¹ = 7   (ends in 7)",
                        "7² = 49  (ends in 9)",
                        "7³ = 343 (ends in 3)",
                        "7⁴ = 2401 (ends in 1)",
                        "7⁵ ends in 7 again — repeating every 4 steps!"
                    ),
                    highlightBox = "To find last digit of 7ⁿ, divide n by 4 and look at the remainder."
                ),
                ReadingSection(
                    heading = "Divisibility Shortcuts",
                    body = "Combine rules for compound divisors like 6, 12, and 15.",
                    workedSteps = listOf(
                        "Rule of 9: Sum of digits is divisible by 9.",
                        "Rule of 11: Alternating sum (+ - + -) is 0 or a multiple of 11.",
                        "Rule of 4: Last two digits form a multiple of 4."
                    )
                )
            ),
            keyTakeaways = listOf(
                "Bases ending in 0, 1, 5, 6 always keep the same last digit for every positive power.",
                "If exponent mod 4 equals 0, use the 4th term in the cycle."
            ),
            keyTerms = listOf(
                "Cyclicity" to "Length of the repeating pattern of unit digits",
                "Modulo (mod)" to "Remainder after integer division"
            ),
            quizQuestions = listOf(
                QuizQuestion("ol1_q1", "What is the units digit of 7²⁰²⁵?", "Cycle of 7: 7, 9, 3, 1", listOf("1", "3", "7", "9"), 2, "2025 ÷ 4 leaves remainder 1, so the units digit matches 7¹ = 7."),
                QuizQuestion("ol1_q2", "Which digit makes 4_72 divisible by 9?", "Sum of digits must be a multiple of 9", listOf("4", "5", "6", "7"), 1, "4 + 7 + 2 = 13. The next multiple of 9 is 18, so the missing digit is 5."),
                QuizQuestion("ol1_q3", "What is the last digit of 2⁴⁰ + 5⁹⁹?", null, listOf("1", "5", "6", "7"), 0, "40 mod 4 = 0 → 2⁴ ends in 6. 5⁹⁹ ends in 5. 6 + 5 = 11 → ends in 1."),
                QuizQuestion("ol1_q4", "A number is divisible by 11 if:", null, listOf("Its last digit is odd", "Alternating sum of digits is divisible by 11", "Sum of digits is even", "Last two digits are 11"), 1, "For example, 2728 → (2+2) - (7+8) = -11, divisible by 11.")
            )
        ),
        ConceptLesson(
            id = "olymp_combinatorics",
            track = StudyTrack.OLYMPIAD,
            badge = "IMO Prep",
            title = "Pigeonhole & Counting Tricks",
            subtitle = "Guarantee outcomes without testing every case",
            readMinutes = 5,
            difficulty = "Intermediate",
            whyItMatters = "Combinatorics tests pure logic. If you put 13 pigeons into 12 holes, at least one hole MUST hold 2 pigeons — simple, yet astonishingly powerful.",
            sections = listOf(
                ReadingSection(
                    heading = "The Pigeonhole Principle",
                    body = "Whenever you look for a 'minimum number to guarantee a match', imagine the worst-case luck first — then add 1.",
                    workedSteps = listOf(
                        "Suppose a drawer has red, blue, and green socks.",
                        "Worst case: you pick 1 red, 1 blue, 1 green (3 picks, no pair).",
                        "The 4th pick MUST match one color you already hold!"
                    ),
                    highlightBox = "Guaranteed pair = (Number of categories) + 1"
                ),
                ReadingSection(
                    heading = "The Handshake Formula",
                    body = "If n people each shake hands once with every other person, each pair is counted twice if you do n × (n - 1).",
                    workedSteps = listOf(
                        "Total handshakes = n(n - 1) ÷ 2",
                        "For 10 players: 10 × 9 ÷ 2 = 45 matches"
                    )
                )
            ),
            keyTakeaways = listOf(
                "Always construct the unluckiest possible sequence first.",
                "Divide by 2 when order does not matter (pairs, handshakes, matches)."
            ),
            keyTerms = listOf(
                "Worst-case" to "Maximum picks possible before forcing a match",
                "nC2" to "Number of unordered pairs from n items"
            ),
            quizQuestions = listOf(
                QuizQuestion("ol2_q1", "How many students guarantee at least 2 share a birth month?", null, listOf("12", "13", "11", "24"), 1, "There are 12 months (holes). Adding 1 gives 13 students."),
                QuizQuestion("ol2_q2", "In a chess tournament of 8 players, everyone plays everyone once. How many games?", null, listOf("28", "56", "32", "16"), 0, "8 × 7 ÷ 2 = 28 games."),
                QuizQuestion("ol2_q3", "A bag has 6 black, 5 white, and 4 gold marbles. Minimum picks for 2 of the same color?", null, listOf("3", "4", "6", "7"), 1, "Worst case picks 1 of each of the 3 colors. The 4th guarantees a match.")
            )
        ),
        ConceptLesson(
            id = "olymp_reasoning",
            track = StudyTrack.OLYMPIAD,
            badge = "Reasoning",
            title = "Sequences & Pattern Decoding",
            subtitle = "Spot second-level differences and alternating series",
            readMinutes = 4,
            difficulty = "Beginner",
            whyItMatters = "Reasoning sections reward calm pattern hunters. Subtracting neighboring terms instantly exposes hidden rules.",
            sections = listOf(
                ReadingSection(
                    heading = "Difference Ladder Method",
                    body = "When a sequence isn't simply +3 or ×2, write the gaps directly underneath it.",
                    workedSteps = listOf(
                        "Sequence:  2,   6,   12,   20,   30,   ?",
                        "Gaps:         +4   +6    +8    +10   +12",
                        "Answer: 30 + 12 = 42!"
                    ),
                    highlightBox = "Always check 1st difference → 2nd difference → alternating pairs."
                )
            ),
            keyTakeaways = listOf(
                "Memorize squares (1, 4, 9, 16, 25...) and cubes (1, 8, 27, 64, 125...).",
                "Watch for interleaved sequences jumping every second term."
            ),
            keyTerms = listOf(
                "Difference Series" to "Pattern hidden inside gaps between consecutive terms"
            ),
            quizQuestions = listOf(
                QuizQuestion("ol3_q1", "Find the next term: 3, 8, 15, 24, 35, ?", null, listOf("46", "48", "49", "50"), 1, "Differences are +5, +7, +9, +11 → next gap is +13 → 35 + 13 = 48."),
                QuizQuestion("ol3_q2", "Find the next term: 1, 1, 2, 3, 5, 8, 13, ?", null, listOf("19", "20", "21", "22"), 2, "Fibonacci sequence: 8 + 13 = 21."),
                QuizQuestion("ol3_q3", "If MATH is coded as NBUI, how is BOOK coded?", "Each letter shifts forward by +1", listOf("CPPL", "CNNK", "BQQL", "DPPM"), 0, "B→C, O→P, O→P, K→L shifts every letter forward by 1, giving CPPL.")
            )
        ),
        ConceptLesson(
            id = "olymp_science",
            track = StudyTrack.OLYMPIAD,
            badge = "NSO Prep",
            title = "Speed, Light & Unit Conversions",
            subtitle = "High-yield Science Olympiad physics shortcuts",
            readMinutes = 5,
            difficulty = "Intermediate",
            whyItMatters = "Nearly half of NSO physics traps come from mixing km/h with m/s or forgetting the Law of Reflection.",
            sections = listOf(
                ReadingSection(
                    heading = "The 5/18 Speed Magic Factor",
                    body = "Since 1 km = 1000 m and 1 hour = 3600 s, 1000/3600 reduces cleanly to 5/18.",
                    workedSteps = listOf(
                        "km/h  →  m/s :  multiply by 5/18",
                        "m/s   →  km/h :  multiply by 18/5",
                        "Example: 72 km/h × 5/18 = 20 m/s"
                    ),
                    highlightBox = "Angle of Incidence (i)  =  Angle of Reflection (r)"
                )
            ),
            keyTakeaways = listOf(
                "Angles in reflection are ALWAYS measured from the normal line, not the mirror surface.",
                "Average speed = Total Distance ÷ Total Time (not always the mean of two speeds!)."
            ),
            keyTerms = listOf(
                "Normal" to "Imaginary line perpendicular (90°) to the mirror surface",
                "Uniform Motion" to "Covering equal distances in equal intervals of time"
            ),
            quizQuestions = listOf(
                QuizQuestion("ol4_q1", "Convert 54 km/h into m/s.", null, listOf("12 m/s", "15 m/s", "18 m/s", "20 m/s"), 1, "54 × 5/18 = 3 × 5 = 15 m/s."),
                QuizQuestion("ol4_q2", "A ray hits a mirror at 30° to the mirror surface. What is the angle of reflection?", "Measure from the normal!", listOf("30°", "45°", "60°", "90°"), 2, "Angle with normal = 90° - 30° = 60°, so angle of reflection is 60°."),
                QuizQuestion("ol4_q3", "A runner goes 60 m in 10 s and rests 10 s, then runs 40 m in 5 s. Average speed?", null, listOf("4 m/s", "5 m/s", "6 m/s", "8 m/s"), 0, "Total distance = 100 m. Total time = 25 s. Average speed = 100 ÷ 25 = 4 m/s.")
            )
        ),

        // ==================== NCERT READER ====================
        ConceptLesson(
            id = "ncert_photosynthesis",
            track = StudyTrack.NCERT,
            badge = "Class 6 • Science",
            title = "Photosynthesis: Food Factories",
            subtitle = "How green leaves turn sunlight into living energy",
            readMinutes = 4,
            difficulty = "Foundation",
            whyItMatters = "Almost every food chain on Earth starts here — understanding photosynthesis explains how plants feed ecosystems and refresh our oxygen.",
            sections = listOf(
                ReadingSection(
                    heading = "Leaves as Solar Kitchens",
                    body = "Green plants are autotrophs because they prepare their own food. Leaves absorb sunlight using a green pigment called chlorophyll. Carbon dioxide enters through tiny pores called stomata on the underside of the leaf, while roots pull up water and minerals through xylem vessels.",
                    highlightBox = "Carbon Dioxide + Water  —(Sunlight + Chlorophyll)→  Glucose + Oxygen"
                ),
                ReadingSection(
                    heading = "Why Stomata Are Guarded",
                    body = "Each stomatal pore is surrounded by two bean-shaped guard cells. They open to let carbon dioxide in and oxygen out, and close during intense heat to prevent water loss."
                )
            ),
            keyTakeaways = listOf(
                "Glucose produced during photosynthesis is stored in plants as starch.",
                "The iodine test turns starch blue-black — a classic NCERT lab proof."
            ),
            keyTerms = listOf(
                "Chlorophyll" to "Green pigment that traps solar energy",
                "Stomata" to "Tiny pores on leaves for gas exchange",
                "Autotroph" to "Organism capable of synthesizing its own food"
            ),
            quizQuestions = listOf(
                QuizQuestion("nc1_q1", "Which gas is released during photosynthesis?", null, listOf("Carbon dioxide", "Nitrogen", "Oxygen", "Methane"), 2, "Plants take in CO₂ and release oxygen (O₂) as a byproduct."),
                QuizQuestion("nc1_q2", "What tiny pores allow leaves to exchange gases?", null, listOf("Xylem", "Stomata", "Roots", "Petals"), 1, "Stomata, bordered by guard cells, regulate gas exchange."),
                QuizQuestion("nc1_q3", "Excess glucose is stored in plants mainly as:", null, listOf("Salt", "Starch", "Chalk", "Oil"), 1, "Starch turns blue-black when tested with iodine solution.")
            )
        ),
        ConceptLesson(
            id = "ncert_triangles",
            track = StudyTrack.NCERT,
            badge = "Class 7 • Maths",
            title = "Triangles & Angle Sum Property",
            subtitle = "Elegant proofs behind the 180° rule and exterior angles",
            readMinutes = 4,
            difficulty = "Foundation",
            whyItMatters = "Triangles are the strongest shapes in bridges, roofs, and architecture because their three angles lock tightly into an unchanging sum.",
            sections = listOf(
                ReadingSection(
                    heading = "Interior Angles Always Sum to 180°",
                    body = "Draw a line parallel to the base of any triangle through its top vertex. By alternate interior angles, all three angles of the triangle align neatly along a straight line — forming exactly 180°!",
                    highlightBox = "∠A + ∠B + ∠C  =  180°"
                ),
                ReadingSection(
                    heading = "The Exterior Angle Shortcut",
                    body = "Extending one side of a triangle creates an exterior angle. Its measure equals the sum of the two opposite interior angles.",
                    workedSteps = listOf(
                        "If interior opposite angles are 50° and 65°:",
                        "Exterior angle = 50° + 65° = 115°"
                    )
                )
            ),
            keyTakeaways = listOf(
                "No triangle can have two right angles or two obtuse angles.",
                "In any triangle, the sum of any two sides is strictly greater than the third side."
            ),
            keyTerms = listOf(
                "Equilateral" to "All 3 sides equal; every angle is 60°",
                "Isosceles" to "Two sides equal; angles opposite them are equal"
            ),
            quizQuestions = listOf(
                QuizQuestion("nc2_q1", "Two angles of a triangle are 45° and 75°. Find the third.", null, listOf("50°", "60°", "65°", "70°"), 1, "180° - (45° + 75°) = 180° - 120° = 60°."),
                QuizQuestion("nc2_q2", "An exterior angle is 120° and one opposite interior angle is 50°. Find the other.", null, listOf("60°", "70°", "80°", "50°"), 1, "Exterior angle = sum of opposite interior angles → 120° - 50° = 70°."),
                QuizQuestion("nc2_q3", "Can a triangle have sides 3 cm, 4 cm, and 8 cm?", null, listOf("Yes", "No", "Only if right-angled", "Only if equilateral"), 1, "3 + 4 = 7, which is less than 8. The triangle inequality fails.")
            )
        ),
        ConceptLesson(
            id = "ncert_force_pressure",
            track = StudyTrack.NCERT,
            badge = "Class 8 • Science",
            title = "Force, Pressure & Everyday Fluids",
            subtitle = "Why sharp knives cut smoothly and broad straps feel light",
            readMinutes = 5,
            difficulty = "Foundation",
            whyItMatters = "Same force, completely different result! Understanding surface area unlocks how snowshoes, dams, and hydraulic lifts work.",
            sections = listOf(
                ReadingSection(
                    heading = "Pressure = Force ÷ Area",
                    body = "Pressure measures how concentrated a force is over a given area. Shrinking the area dramatically multiplies pressure — which is why a tiny pin easily pierces paper while your flat palm cannot.",
                    highlightBox = "Pressure (Pa)  =  Force (N) ÷ Area (m²)"
                ),
                ReadingSection(
                    heading = "Pressure Inside Liquids & Air",
                    body = "Liquids exert pressure in all directions on container walls, and pressure increases steadily with depth — that is why dam walls are built thickest at the bottom! Atmospheric air presses down on us constantly, balanced by the pressure inside our bodies."
                )
            ),
            keyTakeaways = listOf(
                "SI unit of force is Newton (N); SI unit of pressure is Pascal (Pa).",
                "Wider school bag straps reduce pressure on your shoulders by spreading weight over a larger area."
            ),
            keyTerms = listOf(
                "Contact Force" to "Muscular force and friction requiring physical touch",
                "Pascal (Pa)" to "1 Newton of force spread across 1 square meter"
            ),
            quizQuestions = listOf(
                QuizQuestion("nc3_q1", "Why are school bag straps made broad?", null, listOf("To look stylish", "To increase area and reduce pressure", "To increase mass", "To increase friction"), 1, "Larger area spreads the same weight force, lowering pressure on shoulders."),
                QuizQuestion("nc3_q2", "100 N of force acts on an area of 2 m². Calculate pressure.", null, listOf("200 Pa", "50 Pa", "98 Pa", "102 Pa"), 1, "Pressure = Force ÷ Area = 100 ÷ 2 = 50 Pa."),
                QuizQuestion("nc3_q3", "Where is liquid pressure greatest inside a dam?", null, listOf("At the top surface", "In the middle", "At the deepest bottom", "Equal everywhere"), 2, "Liquid pressure rises with depth, so dams are thickest at their base.")
            )
        ),
        ConceptLesson(
            id = "ncert_ohms_law",
            track = StudyTrack.NCERT,
            badge = "Class 10 • Science",
            title = "Electricity & Ohm's Law",
            subtitle = "How voltage, current, and resistance shape every circuit",
            readMinutes = 6,
            difficulty = "Intermediate",
            whyItMatters = "From phone chargers to city grids, Ohm's Law is the cornerstone equation explaining how electrical energy flows safely.",
            sections = listOf(
                ReadingSection(
                    heading = "The Core Law",
                    body = "At constant temperature, the current (I) flowing through a metallic conductor is directly proportional to the potential difference (V) across its ends.",
                    highlightBox = "V  =  I × R     (Volts = Amperes × Ohms)"
                ),
                ReadingSection(
                    heading = "Series vs. Parallel Circuits",
                    body = "In a series chain, one break turns everything off and total resistance adds up. In homes, appliances are wired in parallel so each receives the full supply voltage and works independently.",
                    workedSteps = listOf(
                        "Series:   R_total = R₁ + R₂ + R₃",
                        "Parallel: 1/R_total = 1/R₁ + 1/R₂"
                    )
                )
            ),
            keyTakeaways = listOf(
                "Current is measured with an ammeter connected in series.",
                "Potential difference is measured with a voltmeter connected in parallel."
            ),
            keyTerms = listOf(
                "Ampere (A)" to "SI unit of electric current (flow of charge per second)",
                "Resistance (Ω)" to "Property of a material that opposes current flow"
            ),
            quizQuestions = listOf(
                QuizQuestion("nc4_q1", "A 12 V battery drives 3 A through a lamp. What is its resistance?", null, listOf("4 Ω", "36 Ω", "9 Ω", "15 Ω"), 0, "R = V ÷ I = 12 ÷ 3 = 4 Ω."),
                QuizQuestion("nc4_q2", "How are household lights and fans wired?", null, listOf("In series", "In parallel", "Without voltage", "Randomly"), 1, "Parallel wiring gives every appliance full voltage and independent switches."),
                QuizQuestion("nc4_q3", "Two 6 Ω resistors connected in parallel have an equivalent resistance of:", null, listOf("12 Ω", "6 Ω", "3 Ω", "1 Ω"), 2, "1/R = 1/6 + 1/6 = 2/6 = 1/3 → R = 3 Ω.")
            )
        )
    )

    fun getLesson(id: String): ConceptLesson? = lessons.firstOrNull { it.id == id }

    fun getByTrack(track: StudyTrack): List<ConceptLesson> = lessons.filter { it.track == track }
}
