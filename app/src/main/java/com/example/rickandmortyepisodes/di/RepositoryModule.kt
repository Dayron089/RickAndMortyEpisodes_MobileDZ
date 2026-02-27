package com.example.rickandmortyepisodes.di

import com.example.rickandmortyepisodes.domain.repository.EpisodeRepository
import com.example.rickandmortyepisodes.domain.repository.EpisodeRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindEpisodeRepository(
        impl: EpisodeRepositoryImpl
    ): EpisodeRepository
}
