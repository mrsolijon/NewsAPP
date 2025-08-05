package uz.mrsolijon.newsapp.repository

import kotlinx.coroutines.flow.Flow
import uz.mrsolijon.newsapp.model.News


interface NewsRepository {

    suspend fun getSearchNews(query: String, language: String): Result<List<News>>

    suspend fun upsertNews(news: News)

    suspend fun deleteNews(news: News)

    suspend fun getNewsByCategory(category: String, language: String): Result<List<News>>

    fun getAllNews(): Flow<List<News>>

}