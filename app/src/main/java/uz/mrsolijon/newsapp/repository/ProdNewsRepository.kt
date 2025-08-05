package uz.mrsolijon.newsapp.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import uz.mrsolijon.newsapp.data.local.database.dao.NewsDao
import uz.mrsolijon.newsapp.data.local.database.entity.toNews
import uz.mrsolijon.newsapp.data.remote.network.NewsApi
import uz.mrsolijon.newsapp.data.remote.network.dto.toNews
import uz.mrsolijon.newsapp.model.News
import uz.mrsolijon.newsapp.model.toEntity
import javax.inject.Inject


class ProdNewsRepository @Inject constructor(
    private val remoteSource: NewsApi,
    private val localSource: NewsDao
) : NewsRepository {

    override suspend fun getSearchNews(query: String, language: String): Result<List<News>> =
        runCatching {
            val result = remoteSource.getSearchNews(query, language).results
            result.map {
                it.toNews()
            }
        }

    override suspend fun upsertNews(news: News) = withContext(Dispatchers.IO) {
        localSource.upsertFavouriteNews(news.toEntity())
    }

    override suspend fun deleteNews(news: News) = withContext(Dispatchers.IO) {
        localSource.deleteNews(news.toEntity())
    }

    override suspend fun getNewsByCategory(category: String, language: String): Result<List<News>> =
        runCatching {
            withContext(Dispatchers.IO) {
                val remoteResults = remoteSource.getNewsByCategory(category, language).results
                val localFavourites = localSource.getAllFavouriteNews()
                remoteResults.map { remoteResult ->
                    val isFavourite = localFavourites.first().any { localEntity ->
                        remoteResult.articleId == localEntity.articleId
                    }
                    remoteResult.toNews().copy(isFavourite = isFavourite)
                }
            }
        }

    override fun getAllNews(): Flow<List<News>> =
        localSource.getAllFavouriteNews().map { newsEntities ->
            newsEntities.map {
                it.toNews()
            }
        }
}