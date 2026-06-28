package com.trivia.multiplayer

import com.trivia.domain.model.Difficulty
import com.trivia.domain.model.MultiplayerMode
import com.trivia.domain.model.MultiplayerSession
import com.trivia.domain.model.TriviaGame
import com.trivia.engine.TriviaEngine
import com.trivia.engine.TriviaGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SameDeviceSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerOneGame: TriviaGame? = null
    private var playerTwoGame: TriviaGame? = null
    private var activePlayer = 1
    private var playerOneName = "Player 1"
    private var playerTwoName = "Player 2"

    fun start(playerOne: String, playerTwo: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerOneName = playerOne
        playerTwoName = playerTwo
        val level = TriviaGenerator.generate(seed, 1, difficulty)
        val game = TriviaEngine.createInitialGame(level)
        playerOneGame = game
        playerTwoGame = game
        activePlayer = 1
        publishSession(difficulty, seed, isActive = true)
    }

    fun getActiveGame(): TriviaGame? = if (activePlayer == 1) playerOneGame else playerTwoGame

    fun applyAnswer(optionIndex: Int): TriviaGame? {
        val game = getActiveGame() ?: return null
        if (!TriviaEngine.canAnswer(game)) return game
        var updated = TriviaEngine.submitAnswer(game, optionIndex)
        if (updated == game) return updated
        updated = TriviaEngine.advanceQuestion(updated)

        if (updated.isCompleted) {
            val session = _session.value ?: return updated
            val roundWinnerIsPlayerOne = activePlayer == 1 &&
                updated.score >= (playerTwoGame?.score ?: 0)
            val roundWinnerIsPlayerTwo = activePlayer == 2 &&
                updated.score > (playerOneGame?.score ?: 0)
            val newLocalScore = session.localScore + if (roundWinnerIsPlayerOne) 1 else 0
            val newRemoteScore = session.remoteScore + if (roundWinnerIsPlayerTwo) 1 else 0
            val newLevel = TriviaGenerator.generate(
                session.seed + newLocalScore + newRemoteScore,
                newLocalScore + newRemoteScore + 1,
                session.difficulty
            )
            val newGame = TriviaEngine.createInitialGame(newLevel)
            playerOneGame = newGame
            playerTwoGame = newGame
            activePlayer = if (roundWinnerIsPlayerOne) 2 else 1
            _session.value = session.copy(
                localScore = newLocalScore,
                remoteScore = newRemoteScore,
                activePlayerName = if (activePlayer == 1) playerOneName else playerTwoName
            )
            return updated
        }

        playerOneGame = updated
        playerTwoGame = updated
        activePlayer = if (activePlayer == 1) 2 else 1
        publishSession(
            difficulty = _session.value?.difficulty ?: Difficulty.MEDIUM,
            seed = _session.value?.seed ?: System.currentTimeMillis(),
            isActive = true
        )
        return updated
    }

    fun end() {
        _session.value = null
        playerOneGame = null
        playerTwoGame = null
        activePlayer = 1
    }

    private fun publishSession(difficulty: Difficulty, seed: Long, isActive: Boolean) {
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerOneName,
            remotePlayerName = playerTwoName,
            activePlayerName = if (activePlayer == 1) playerOneName else playerTwoName,
            localScore = _session.value?.localScore ?: 0,
            remoteScore = _session.value?.remoteScore ?: 0,
            isActive = isActive,
            seed = seed,
            difficulty = difficulty
        )
    }
}
