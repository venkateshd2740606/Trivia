package com.trivia.presentation.ui.screens.stats

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.trivia.R
import com.trivia.presentation.ui.util.localizedTitle
import com.trivia.presentation.viewmodel.StatsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsScreen(onNavigateBack: () -> Unit, viewModel: StatsViewModel = hiltViewModel()) {
    val stats by viewModel.stats.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.statistics)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back))
                    }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HighlightCard(
                title = stringResource(R.string.current_streak),
                value = stats.currentStreak.toString(),
                subtitle = stringResource(R.string.longest_streak) + ": ${stats.longestStreak}",
                icon = { Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = MaterialTheme.colorScheme.error) }
            )

            HighlightCard(
                title = stringResource(R.string.best_quiz_score),
                value = stats.bestQuizScore.toString(),
                subtitle = stringResource(R.string.total_correct, stats.totalCorrectAnswers),
                icon = { Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
            )

            ProgressStatCard(
                label = stringResource(R.string.win_rate),
                value = "${(stats.winRate * 100).toInt()}%",
                progress = stats.winRate
            )

            if (stats.poursTotal > 0) {
                ProgressStatCard(
                    label = stringResource(R.string.accuracy_rate),
                    value = "${(stats.accuracyRate * 100).toInt()}%",
                    progress = stats.accuracyRate
                )
            }

            StatRow(stringResource(R.string.level_label), stringResource(R.string.level_display, stats.level))
            StatRow(stringResource(R.string.rank_label), stats.rank.localizedTitle())
            StatRow(stringResource(R.string.games_played), stats.gamesPlayed.toString())
            StatRow(stringResource(R.string.games_won), stats.gamesWon.toString())
            StatRow(stringResource(R.string.perfect_games), stats.perfectGames.toString())
            StatRow(stringResource(R.string.questions_answered), stats.poursTotal.toString())
            StatRow(stringResource(R.string.endless_high_score), stats.endlessHighScore.toString())
            StatRow(stringResource(R.string.total_xp), stats.xpPoints.toString())
        }
    }
}

@Composable
private fun HighlightCard(
    title: String,
    value: String,
    subtitle: String,
    icon: @Composable () -> Unit
) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
        Row(
            Modifier.padding(20.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onPrimaryContainer)
                Text(
                    value,
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f))
            }
            icon()
        }
    }
}

@Composable
private fun ProgressStatCard(label: String, value: String, progress: Float) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(label)
                Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            LinearProgressIndicator(
                progress = { progress.coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxWidth().height(8.dp),
            )
        }
    }
}

@Composable
private fun StatRow(label: String, value: String) {
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label)
            Text(value, style = MaterialTheme.typography.titleMedium)
        }
    }
}
