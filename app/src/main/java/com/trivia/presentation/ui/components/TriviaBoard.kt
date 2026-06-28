package com.trivia.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.trivia.R
import com.trivia.domain.model.TriviaGame

@Composable
fun TriviaBoard(
    game: TriviaGame,
    reducedMotion: Boolean,
    onAnswerClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val boardDescription = stringResource(R.string.color_sort)
    val question = game.currentQuestion ?: return
    val questionIndex = game.currentQuestionIndex
    val eliminated = game.eliminatedOptions.getOrElse(questionIndex) { emptySet() }
    val totalQuestions = game.level.questions.size
    val progress = (questionIndex.toFloat() / totalQuestions).coerceIn(0f, 1f)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
            .semantics { contentDescription = boardDescription },
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.question_progress, questionIndex + 1, totalQuestions),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            CategoryChip(question.category.displayName)
        }

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ScoreBadge(label = stringResource(R.string.score), value = game.score.toString())
            ScoreBadge(label = stringResource(R.string.streak), value = game.streak.toString(), highlight = game.streak > 0)
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            tonalElevation = 2.dp
        ) {
            Text(
                text = question.question,
                modifier = Modifier.padding(20.dp),
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            question.options.forEachIndexed { index, option ->
                val isEliminated = index in eliminated
                val wasAnswered = game.answers.getOrNull(questionIndex) != null || game.awaitingAdvance
                val selectedAnswer = game.answers.getOrNull(questionIndex)
                val showResult = wasAnswered
                val isCorrect = index == question.correctIndex

                AnswerOption(
                    label = option,
                    optionIndex = index,
                    contentDescription = stringResource(R.string.cd_answer_option, index + 1),
                    enabled = !isEliminated && !wasAnswered,
                    eliminated = isEliminated,
                    showCorrect = showResult && isCorrect,
                    showWrong = showResult && selectedAnswer == index && !isCorrect,
                    onClick = { onAnswerClick(index) }
                )
            }
        }

        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun CategoryChip(category: String) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Text(
            text = category,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}

@Composable
private fun ScoreBadge(label: String, value: String, highlight: Boolean = false) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (highlight) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceVariant
        }
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, style = MaterialTheme.typography.labelSmall)
            Text(
                value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = if (highlight) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun AnswerOption(
    label: String,
    optionIndex: Int,
    contentDescription: String,
    enabled: Boolean,
    eliminated: Boolean,
    showCorrect: Boolean,
    showWrong: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = when {
        showCorrect -> MaterialTheme.colorScheme.primaryContainer
        showWrong -> MaterialTheme.colorScheme.errorContainer
        eliminated -> MaterialTheme.colorScheme.surface.copy(alpha = 0.4f)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val borderColor = when {
        showCorrect -> MaterialTheme.colorScheme.primary
        showWrong -> MaterialTheme.colorScheme.error
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(1.5.dp, borderColor, RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .clickable(enabled = enabled) { onClick() }
            .padding(16.dp)
            .semantics { this.contentDescription = contentDescription }
    ) {
        Text(
            text = if (eliminated) "— $label" else label,
            style = MaterialTheme.typography.bodyLarge,
            color = if (eliminated) {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
            } else {
                MaterialTheme.colorScheme.onSurface
            }
        )
    }
}

@Composable
fun GameStatChip(label: String, value: String, modifier: Modifier = Modifier) {
    Text(
        text = "$label: $value",
        style = MaterialTheme.typography.labelLarge,
        modifier = modifier
    )
}
