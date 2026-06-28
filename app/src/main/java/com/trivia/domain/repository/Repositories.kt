package com.trivia.domain.repository

import com.trivia.domain.model.Achievement
import com.trivia.domain.model.ChallengeRecord
import com.trivia.domain.model.ChallengeType
import com.trivia.domain.model.TriviaGame
import com.trivia.domain.model.TriviaLevel
import com.trivia.domain.model.Difficulty
import com.trivia.domain.model.EconomyState
import com.trivia.domain.model.PuzzleProfile
import com.trivia.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): TriviaGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): TriviaGame
    suspend fun createTutorialGame(tutorialIndex: Int): TriviaGame?
    suspend fun createEndlessGame(wave: Int): TriviaGame
    suspend fun saveGame(game: TriviaGame): Long
    suspend fun getGame(gameId: Long): TriviaGame?
    suspend fun getInProgressGame(): TriviaGame?
    fun observeInProgressGame(): Flow<TriviaGame?>
    suspend fun completeGame(game: TriviaGame): TriviaGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): TriviaLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): TriviaGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: TriviaGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: TriviaGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.trivia.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.trivia.domain.model.UserPreferences) -> com.trivia.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
