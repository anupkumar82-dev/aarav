package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.VedicTrainer
import com.example.ui.components.TrackBadgeChip
import com.example.ui.theme.EducatorTheme
import com.example.ui.theme.JetBrainsMonoFontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VedicDrillScreen(
    initialSutraId: String,
    onProblemSolved: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val sutras = listOf(
        "ekadhikena" to "Ends in 5²",
        "nikhilam" to "Near 100",
        "eleven" to "×11 Trick",
        "nines" to "×99 Trick",
        "urdhva" to "Any 2×2"
    )

    var activeSutra by remember { mutableStateOf(initialSutraId) }
    var problem by remember(activeSutra) { mutableStateOf(VedicTrainer.generateProblem(activeSutra)) }
    var userInput by remember { mutableStateOf("") }
    var showHint by remember { mutableStateOf(false) }
    var feedback by remember { mutableStateOf<Boolean?>(null) } // true=correct, false=wrong
    var drillStreak by remember { mutableIntStateOf(0) }
    var solvedTotal by remember { mutableIntStateOf(0) }

    fun checkAnswer() {
        val parsed = userInput.trim().replace(",", "").toIntOrNull() ?: return
        val correct = parsed == problem.answer
        feedback = correct
        if (correct) {
            drillStreak++
            solvedTotal++
            onProblemSolved(activeSutra)
        } else {
            drillStreak = 0
            showHint = true
        }
    }

    fun nextProblem() {
        problem = VedicTrainer.generateProblem(activeSutra)
        userInput = ""
        showHint = false
        feedback = null
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = androidx.compose.foundation.layout.WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                windowInsets = androidx.compose.foundation.layout.WindowInsets(0, 0, 0, 0),
                title = { Text("Vedic Speed Trainer", style = MaterialTheme.typography.titleMedium) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("vedic_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    TrackBadgeChip(
                        text = "⚡ $drillStreak streak",
                        accent = EducatorTheme.colors.vedicAccent,
                        container = EducatorTheme.colors.vedicContainer,
                        modifier = Modifier.padding(end = 12.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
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
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    sutras.forEach { (id, label) ->
                        FilterChip(
                            selected = activeSutra == id,
                            onClick = {
                                activeSutra = id
                                userInput = ""
                                showHint = false
                                feedback = null
                            },
                            label = { Text(label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = EducatorTheme.colors.vedicContainer,
                                selectedLabelColor = EducatorTheme.colors.vedicAccent
                            )
                        )
                    }
                }

                // Problem Card
                Surface(
                    shape = MaterialTheme.shapes.extraLarge,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.5.dp, EducatorTheme.colors.vedicAccent.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        TrackBadgeChip(
                            text = problem.sutraName.uppercase(),
                            accent = EducatorTheme.colors.vedicAccent,
                            container = EducatorTheme.colors.vedicContainer
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = problem.expression,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 36.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = problem.shortcutRule,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                OutlinedTextField(
                    value = userInput,
                    onValueChange = {
                        userInput = it.filter { ch -> ch.isDigit() }
                        if (feedback == false) feedback = null
                    },
                    label = { Text("Type your mental answer") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(onDone = { checkAnswer() }),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("vedic_answer_input")
                )

                // Feedback Card
                AnimatedVisibility(visible = feedback != null) {
                    val isRight = feedback == true
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = if (isRight) EducatorTheme.colors.successContainer else EducatorTheme.colors.errorContainerSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = if (isRight) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                contentDescription = null,
                                tint = if (isRight) EducatorTheme.colors.onSuccessContainer else EducatorTheme.colors.onErrorContainerSoft
                            )
                            Text(
                                text = if (isRight) {
                                    "Lightning fast! ${problem.answer} (+5 XP)"
                                } else {
                                    "Not quite — check the Vedic steps below."
                                },
                                style = MaterialTheme.typography.titleSmall,
                                color = if (isRight) EducatorTheme.colors.onSuccessContainer else EducatorTheme.colors.onErrorContainerSoft
                            )
                        }
                    }
                }

                // Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { showHint = !showHint },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("vedic_hint_button")
                    ) {
                        Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (showHint) "Hide Steps" else "Show Steps")
                    }
                    if (feedback == true) {
                        Button(
                            onClick = { nextProblem() },
                            colors = ButtonDefaults.buttonColors(containerColor = EducatorTheme.colors.vedicAccent),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1.2f)
                                .height(50.dp)
                                .testTag("vedic_next_button")
                        ) {
                            Text("Next Problem")
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                        }
                    } else {
                        Button(
                            onClick = { checkAnswer() },
                            enabled = userInput.isNotBlank(),
                            colors = ButtonDefaults.buttonColors(containerColor = EducatorTheme.colors.vedicAccent),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1.2f)
                                .height(50.dp)
                                .testTag("vedic_check_button")
                        ) {
                            Icon(Icons.Rounded.Bolt, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Check")
                        }
                    }
                }

                // Worked Vedic Steps Reveal
                AnimatedVisibility(visible = showHint) {
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = EducatorTheme.colors.vedicContainer,
                        border = BorderStroke(1.dp, EducatorTheme.colors.vedicAccent.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Step-by-Step Sutra Solution",
                                style = MaterialTheme.typography.titleSmall,
                                color = EducatorTheme.colors.vedicAccent
                            )
                            problem.steps.forEach { step ->
                                Text(
                                    text = "• $step",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                Text(
                    text = "Solved this session: $solvedTotal problems",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
