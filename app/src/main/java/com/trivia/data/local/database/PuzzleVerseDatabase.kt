package com.trivia.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.trivia.data.local.database.dao.AchievementDao
import com.trivia.data.local.database.dao.ChallengeDao
import com.trivia.data.local.database.dao.EconomyDao
import com.trivia.data.local.database.dao.GameDao
import com.trivia.data.local.database.dao.ProfileDao
import com.trivia.data.local.database.dao.StatsDao
import com.trivia.data.local.database.entity.ProfileEntity
import com.trivia.data.local.database.entity.AchievementEntity
import com.trivia.data.local.database.entity.ChallengeEntity
import com.trivia.data.local.database.entity.EconomyEntity
import com.trivia.data.local.database.entity.GameEntity
import com.trivia.data.local.database.entity.StatsEntity

@Database(
    entities = [
        GameEntity::class,
        StatsEntity::class,
        AchievementEntity::class,
        ChallengeEntity::class,
        EconomyEntity::class,
        ProfileEntity::class
    ],
    version = 4,
    exportSchema = true
)
abstract class TriviaDatabase : RoomDatabase() {
    abstract fun gameDao(): GameDao
    abstract fun statsDao(): StatsDao
    abstract fun achievementDao(): AchievementDao
    abstract fun challengeDao(): ChallengeDao
    abstract fun economyDao(): EconomyDao
    abstract fun profileDao(): ProfileDao
}
