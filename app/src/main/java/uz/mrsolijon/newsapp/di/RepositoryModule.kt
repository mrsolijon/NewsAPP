package uz.mrsolijon.newsapp.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import uz.mrsolijon.newsapp.repository.NewsRepository
import uz.mrsolijon.newsapp.repository.ProdNewsRepository
import javax.inject.Singleton


@InstallIn(SingletonComponent::class)
@Module
abstract class RepositoryModule {

    @Singleton
    @Binds
    abstract fun bindNewsRepository(repository: ProdNewsRepository): NewsRepository

}