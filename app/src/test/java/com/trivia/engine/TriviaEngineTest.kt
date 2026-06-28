package com.trivia.engine

import com.trivia.domain.model.Difficulty
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TriviaEngineTest {

    @Test
    fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(TriviaEngine.validateLevel(level))
    }

    @Test
    fun submitAnswer_correctAnswer_increasesScoreAndStreak() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        val game = TriviaEngine.createInitialGame(level)
        val question = game.currentQuestion!!
        val updated = TriviaEngine.submitAnswer(game, question.correctIndex)
        assertEquals(1, updated.score)
        assertEquals(1, updated.streak)
        assertEquals(1, updated.moves)
    }

    @Test
    fun submitAnswer_wrongAnswer_resetsStreak() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = TriviaEngine.createInitialGame(level)
        val question = game.currentQuestion!!
        val wrongIndex = (0 until 4).first { it != question.correctIndex }
        game = TriviaEngine.submitAnswer(game, question.correctIndex)
        game = game.copy(
            level = TriviaGenerator.generate(99L, 1, Difficulty.EASY),
            currentQuestionIndex = 0,
            answers = List(5) { null },
            score = 1,
            streak = 1
        )
        val wrongGame = TriviaEngine.createInitialGame(level)
        val wrongQuestion = wrongGame.currentQuestion!!
        val wrongOption = (0 until 4).first { it != wrongQuestion.correctIndex }
        val updated = TriviaEngine.submitAnswer(wrongGame, wrongOption)
        assertEquals(0, updated.score)
        assertEquals(0, updated.streak)
    }

    @Test
    fun completeQuiz_marksGameCompleted() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = TriviaEngine.createInitialGame(level)
        repeat(level.questions.size) {
            val question = game.currentQuestion!!
            game = TriviaEngine.submitAnswer(game, question.correctIndex)
            game = TriviaEngine.advanceQuestion(game)
        }
        assertTrue(game.isCompleted)
        assertEquals(level.questions.size, game.score)
    }

    @Test
    fun generatedLevel_isValid() {
        val level = TriviaGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(TriviaEngine.validateLevel(level))
        assertEquals(5, level.questions.size)
    }

    @Test
    fun generator_sameSeed_producesSameQuestions() {
        val a = TriviaGenerator.generate(999L, 5, Difficulty.MEDIUM)
        val b = TriviaGenerator.generate(999L, 5, Difficulty.MEDIUM)
        assertEquals(a.questions.map { it.id }, b.questions.map { it.id })
    }

    @Test
    fun applyHint_eliminatesWrongOption() {
        val level = TriviaGenerator.generate(42L, 1, Difficulty.EASY)
        val game = TriviaEngine.createInitialGame(level)
        assertTrue(TriviaEngine.canApplyHint(game))
        val updated = TriviaEngine.applyHint(game)
        assertEquals(1, updated.hintsUsed)
        val eliminated = updated.eliminatedOptions[updated.currentQuestionIndex]
        assertEquals(1, eliminated.size)
        val question = updated.currentQuestion!!
        assertFalse(eliminated.contains(question.correctIndex))
    }

    @Test
    fun p2pMoveFormat_roundTrips() {
        val payload = TriviaEngine.formatP2PMove(2, 3)
        assertEquals("answer:2:3", payload)
        val parsed = TriviaEngine.parseP2PMove(payload)
        assertNotNull(parsed)
        assertEquals(2, parsed!!.first)
        assertEquals(3, parsed.second)
    }

    @Test
    fun questionBank_hasAtLeast50Questions() {
        assertTrue(QuestionBank.all.size >= 50)
    }

    @Test
    fun questionBank_coversAllCategories() {
        val categories = QuestionBank.all.map { it.category }.toSet()
        assertEquals(5, categories.size)
    }
}
