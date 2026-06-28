package com.trivia.di

import android.content.Context
import androidx.room.Room
import com.trivia.data.local.database.TriviaDatabase
import com.trivia.data.local.database.dao.AchievementDao
import com.trivia.data.local.database.dao.ChallengeDao
import com.trivia.data.local.database.dao.EconomyDao
import com.trivia.data.local.database.dao.GameDao
import com.trivia.data.local.database.dao.ProfileDao
import com.trivia.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TriviaDatabase =
        Room.databaseBuilder(context, TriviaDatabase::class.java, "trivia.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: TriviaDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: TriviaDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: TriviaDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: TriviaDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: TriviaDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: TriviaDatabase): ProfileDao = db.profileDao()
}
