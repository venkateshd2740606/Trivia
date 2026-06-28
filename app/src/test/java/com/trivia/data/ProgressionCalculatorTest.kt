package com.trivia.data

import com.trivia.domain.model.Difficulty
import com.trivia.domain.model.GameStatus
import com.trivia.engine.TriviaEngine
import com.trivia.engine.TriviaGenerator
import com.trivia.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = TriviaGenerator.generate(1L, 1, Difficulty.EASY)
        val game = TriviaEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = TriviaGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = TriviaEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = TriviaEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
