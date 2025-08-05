package uz.mrsolijon.newsapp.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import uz.mrsolijon.newsapp.data.local.database.NewsDatabase
import uz.mrsolijon.newsapp.data.local.database.dao.NewsDao
import uz.mrsolijon.newsapp.utils.Constants
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Singleton
    @Provides
    fun provideNewsDatabase(@ApplicationContext context: Context): NewsDatabase {
        return Room
            .databaseBuilder(
                context, NewsDatabase::class.java,
                Constants.DATABASE_NAME
            )
            .build()
    }

    @Singleton
    @Provides
    fun provideNewsDao(database: NewsDatabase): NewsDao {
        return database.dao()
    }

}