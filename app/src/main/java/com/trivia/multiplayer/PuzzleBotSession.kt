package com.trivia.multiplayer

import com.trivia.domain.model.TriviaGame
import com.trivia.domain.model.Difficulty
import com.trivia.domain.model.MultiplayerMode
import com.trivia.domain.model.MultiplayerSession
import com.trivia.engine.TriviaEngine
import com.trivia.engine.TriviaGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: TriviaGame? = null
    private var botGame: TriviaGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = TriviaGenerator.generate(seed, 1, difficulty)
        val game = TriviaEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): TriviaGame? = playerGame

    fun applyPlayerAnswer(optionIndex: Int): TriviaGame? {
        val game = playerGame ?: return null
        var updated = TriviaEngine.submitAnswer(game, optionIndex)
        updated = TriviaEngine.advanceQuestion(updated)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): TriviaGame? {
        val game = botGame ?: return null
        val answer = TriviaEngine.botAnswer(game) ?: return game
        var updated = TriviaEngine.submitAnswer(game, answer)
        updated = TriviaEngine.advanceQuestion(updated)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = TriviaGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = TriviaEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun isBotThinking(): Boolean = false

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
