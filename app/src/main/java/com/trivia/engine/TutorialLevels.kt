package com.trivia.engine

import com.trivia.domain.model.Difficulty
import com.trivia.domain.model.TriviaCategory
import com.trivia.domain.model.TriviaLevel
import com.trivia.domain.model.TriviaQuestion

object TutorialLevels {

    val all: List<TriviaLevel> = listOf(
        level1Basics(),
        level2Categories(),
        level3Science(),
        level4Mixed(),
        level5Challenge()
    )

    fun getTutorialLevel(index: Int): TriviaLevel? = all.getOrNull(index)

    private fun level1Basics(): TriviaLevel = TriviaLevel(
        seed = 1,
        levelNumber = 1,
        difficulty = Difficulty.BEGINNER,
        isTutorial = true,
        questions = listOf(
            pick(10, TriviaCategory.SCIENCE),
            pick(37, TriviaCategory.GEOGRAPHY),
            pick(25, TriviaCategory.SPORTS)
        )
    )

    private fun level2Categories(): TriviaLevel = TriviaLevel(
        seed = 2,
        levelNumber = 2,
        difficulty = Difficulty.BEGINNER,
        isTutorial = true,
        questions = listOf(
            pick(13, TriviaCategory.HISTORY),
            pick(49, TriviaCategory.ENTERTAINMENT),
            pick(2, TriviaCategory.SCIENCE),
            pick(38, TriviaCategory.GEOGRAPHY)
        )
    )

    private fun level3Science(): TriviaLevel = TriviaLevel(
        seed = 3,
        levelNumber = 3,
        difficulty = Difficulty.EASY,
        isTutorial = true,
        questions = listOf(
            pick(5, TriviaCategory.SCIENCE),
            pick(7, TriviaCategory.SCIENCE),
            pick(9, TriviaCategory.SCIENCE),
            pick(30, TriviaCategory.SPORTS),
            pick(51, TriviaCategory.ENTERTAINMENT)
        )
    )

    private fun level4Mixed(): TriviaLevel = TriviaLevel(
        seed = 4,
        levelNumber = 4,
        difficulty = Difficulty.EASY,
        isTutorial = true,
        questions = listOf(
            pick(14, TriviaCategory.HISTORY),
            pick(32, TriviaCategory.SPORTS),
            pick(42, TriviaCategory.GEOGRAPHY),
            pick(54, TriviaCategory.ENTERTAINMENT),
            pick(11, TriviaCategory.SCIENCE)
        )
    )

    private fun level5Challenge(): TriviaLevel = TriviaLevel(
        seed = 5,
        levelNumber = 5,
        difficulty = Difficulty.MEDIUM,
        isTutorial = true,
        questions = listOf(
            pick(8, TriviaCategory.SCIENCE),
            pick(21, TriviaCategory.HISTORY),
            pick(31, TriviaCategory.SPORTS),
            pick(40, TriviaCategory.GEOGRAPHY),
            pick(50, TriviaCategory.ENTERTAINMENT)
        )
    )

    private fun pick(id: Int, @Suppress("UNUSED_PARAMETER") category: TriviaCategory): TriviaQuestion =
        QuestionBank.byId(id)!!
}
