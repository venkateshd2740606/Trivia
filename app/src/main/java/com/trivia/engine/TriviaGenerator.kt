package com.trivia.engine

import com.trivia.domain.model.Difficulty
import com.trivia.domain.model.GenerationProfile
import com.trivia.domain.model.TriviaCategory
import com.trivia.domain.model.TriviaLevel
import com.trivia.domain.model.TriviaQuestion
import kotlin.random.Random

object TriviaGenerator {

    fun generate(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        generationProfile: GenerationProfile = GenerationProfile()
    ): TriviaLevel {
        val questionCount = questionCountFor(difficulty)
        val questions = selectQuestions(seed, questionCount, difficulty, generationProfile)
        return TriviaLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            questions = questions,
            isEndless = difficulty == Difficulty.ENDLESS
        )
    }

    fun generateForChallenge(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): TriviaLevel = generate(seed, levelNumber, difficulty)

    fun seedFromLevelNumber(levelNumber: Int, difficulty: Difficulty): Long {
        val difficultyOffset = difficulty.ordinal * 100_000L
        return levelNumber.toLong() * 9973L + difficultyOffset + 42L
    }

    fun formatShareText(seed: Long, levelNumber: Int, difficulty: Difficulty): String =
        "Trivia Quiz\nSeed: $seed\nLevel: $levelNumber\nDifficulty: ${difficulty.name}"

    fun selectQuestions(
        seed: Long,
        count: Int,
        difficulty: Difficulty,
        profile: GenerationProfile = GenerationProfile()
    ): List<TriviaQuestion> {
        val random = Random(seed)
        val pool = QuestionBank.all.shuffled(random)
        val categories = TriviaCategory.entries.toList()
        val selected = mutableListOf<TriviaQuestion>()
        val usedIds = mutableSetOf<Int>()

        val categoryOrder = categories.shuffled(random).toMutableList()
        repeat(count) { index ->
            val preferredCategory = categoryOrder[index % categoryOrder.size]
            val candidate = pool.firstOrNull { question ->
                question.id !in usedIds &&
                    (question.category == preferredCategory || index >= categories.size)
            } ?: pool.first { it.id !in usedIds }

            usedIds.add(candidate.id)
            selected.add(shuffleOptions(candidate, random.nextLong()))
        }

        return selected.map { shuffleOptions(it, random.nextLong()) }
    }

    fun shuffleOptions(question: TriviaQuestion, shuffleSeed: Long): TriviaQuestion {
        val random = Random(shuffleSeed)
        val indices = question.options.indices.shuffled(random)
        val shuffledOptions = indices.map { question.options[it] }
        val newCorrectIndex = indices.indexOf(question.correctIndex)
        return question.copy(options = shuffledOptions, correctIndex = newCorrectIndex)
    }

    private fun questionCountFor(difficulty: Difficulty): Int = when (difficulty) {
        Difficulty.BEGINNER, Difficulty.EASY, Difficulty.MEDIUM,
        Difficulty.HARD, Difficulty.EXPERT, Difficulty.MASTER -> TriviaLevel.CAMPAIGN_QUESTIONS
        Difficulty.ENDLESS -> TriviaLevel.CAMPAIGN_QUESTIONS
    }
}
