package com.trivia.engine

import com.trivia.domain.model.GameStatus
import com.trivia.domain.model.TriviaGame
import com.trivia.domain.model.TriviaLevel
import com.trivia.domain.model.TriviaQuestion

object TriviaEngine {

    fun createInitialGame(level: TriviaLevel): TriviaGame = TriviaGame(
        level = level,
        answers = List(level.questions.size) { null },
        eliminatedOptions = List(level.questions.size) { emptySet() }
    )

    fun validateLevel(level: TriviaLevel): Boolean {
        if (level.questions.isEmpty()) return false
        return level.questions.all { question ->
            question.options.size == TriviaLevel.OPTIONS_PER_QUESTION &&
                question.correctIndex in 0 until TriviaLevel.OPTIONS_PER_QUESTION
        }
    }

    fun currentQuestion(game: TriviaGame): TriviaQuestion? =
        game.level.questions.getOrNull(game.currentQuestionIndex)

    fun canAnswer(game: TriviaGame): Boolean =
        !game.isCompleted && !game.awaitingAdvance && game.currentQuestionIndex < game.level.questions.size &&
            game.answers.getOrNull(game.currentQuestionIndex) == null

    fun advanceQuestion(game: TriviaGame): TriviaGame {
        if (!game.awaitingAdvance) return game
        val nextIndex = game.currentQuestionIndex + 1
        val allAnswered = nextIndex >= game.level.questions.size
        val now = System.currentTimeMillis()
        return game.copy(
            currentQuestionIndex = if (allAnswered) game.currentQuestionIndex else nextIndex,
            awaitingAdvance = false,
            lastAnswerCorrect = null,
            status = if (allAnswered) GameStatus.COMPLETED else game.status,
            completedAt = if (allAnswered) now else game.completedAt,
            lastPlayedAt = now
        )
    }

    fun isCorrect(game: TriviaGame, questionIndex: Int, optionIndex: Int): Boolean {
        val question = game.level.questions.getOrNull(questionIndex) ?: return false
        return optionIndex == question.correctIndex
    }

    fun submitAnswer(game: TriviaGame, optionIndex: Int): TriviaGame {
        if (!canAnswer(game)) return game
        val questionIndex = game.currentQuestionIndex
        if (optionIndex !in 0 until TriviaLevel.OPTIONS_PER_QUESTION) return game
        if (optionIndex in game.eliminatedOptions[questionIndex]) return game

        val correct = isCorrect(game, questionIndex, optionIndex)
        val newScore = game.score + if (correct) 1 else 0
        val newStreak = if (correct) game.streak + 1 else 0
        val newBestStreak = maxOf(game.bestStreak, newStreak)

        val newAnswers = game.answers.toMutableList()
        newAnswers[questionIndex] = optionIndex

        val now = System.currentTimeMillis()

        return game.copy(
            answers = newAnswers,
            score = newScore,
            streak = newStreak,
            bestStreak = newBestStreak,
            moves = game.moves + 1,
            awaitingAdvance = true,
            lastAnswerCorrect = correct,
            lastPlayedAt = now
        )
    }

    fun isWon(game: TriviaGame): Boolean = game.isCompleted

    fun isQuizFinished(game: TriviaGame): Boolean =
        game.isCompleted || (game.awaitingAdvance && game.currentQuestionIndex >= game.level.questions.size - 1)

    fun canApplyHint(game: TriviaGame): Boolean {
        if (!canAnswer(game)) return false
        val question = currentQuestion(game) ?: return false
        val eliminated = game.eliminatedOptions[game.currentQuestionIndex]
        val wrongOptions = (0 until TriviaLevel.OPTIONS_PER_QUESTION)
            .filter { it != question.correctIndex && it !in eliminated }
        return wrongOptions.isNotEmpty()
    }

    fun applyHint(game: TriviaGame): TriviaGame {
        if (!canApplyHint(game)) return game
        val question = currentQuestion(game) ?: return game
        val questionIndex = game.currentQuestionIndex
        val eliminated = game.eliminatedOptions[questionIndex]
        val wrongToEliminate = (0 until TriviaLevel.OPTIONS_PER_QUESTION)
            .first { it != question.correctIndex && it !in eliminated }

        val newEliminated = game.eliminatedOptions.toMutableList()
        newEliminated[questionIndex] = eliminated + wrongToEliminate

        return game.copy(
            eliminatedOptions = newEliminated,
            hintsUsed = game.hintsUsed + 1,
            lastPlayedAt = System.currentTimeMillis()
        )
    }

    fun optimalScore(game: TriviaGame): Int = game.level.questions.size

    fun formatP2PMove(questionIndex: Int, optionIndex: Int): String =
        "answer:$questionIndex:$optionIndex"

    fun parseP2PMove(payload: String): Pair<Int, Int>? {
        if (!payload.startsWith("answer:")) return null
        val parts = payload.removePrefix("answer:").split(":")
        if (parts.size != 2) return null
        val questionIndex = parts[0].toIntOrNull() ?: return null
        val optionIndex = parts[1].toIntOrNull() ?: return null
        return questionIndex to optionIndex
    }

    fun applyRemoteAnswer(game: TriviaGame, questionIndex: Int, optionIndex: Int): TriviaGame {
        if (questionIndex != game.currentQuestionIndex) return game
        return submitAnswer(game, optionIndex)
    }

    fun botAnswer(game: TriviaGame, accuracy: Float = 0.75f): Int? {
        val question = currentQuestion(game) ?: return null
        val eliminated = game.eliminatedOptions[game.currentQuestionIndex]
        val available = (0 until TriviaLevel.OPTIONS_PER_QUESTION).filter { it !in eliminated }
        if (available.isEmpty()) return null
        return if (kotlin.random.Random.nextFloat() < accuracy) {
            question.correctIndex
        } else {
            available.filter { it != question.correctIndex }.randomOrNull() ?: question.correctIndex
        }
    }
}
