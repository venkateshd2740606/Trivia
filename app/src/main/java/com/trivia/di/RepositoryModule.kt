package com.trivia.di

import com.trivia.data.repository.ChallengeRepositoryImpl
import com.trivia.data.repository.GameRepositoryImpl
import com.trivia.data.repository.PreferencesRepositoryImpl
import com.trivia.data.repository.ProgressionRepositoryImpl
import com.trivia.domain.repository.ChallengeRepository
import com.trivia.domain.repository.GameRepository
import com.trivia.domain.repository.PreferencesRepository
import com.trivia.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
}
