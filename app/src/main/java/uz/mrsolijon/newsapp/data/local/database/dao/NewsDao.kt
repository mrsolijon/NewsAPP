package uz.mrsolijon.newsapp.data.local.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow
import uz.mrsolijon.newsapp.data.local.database.entity.NewsEntity


@Dao
interface NewsDao {

    @Query("SELECT * FROM news")
    fun getAllFavouriteNews(): Flow<List<NewsEntity>>

    @Upsert
    suspend fun upsertFavouriteNews(newsEntity: NewsEntity)

    @Delete
    suspend fun deleteNews(newsEntity: NewsEntity)

}