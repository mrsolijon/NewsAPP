package uz.mrsolijon.newsapp.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import uz.mrsolijon.newsapp.model.News
import uz.mrsolijon.newsapp.utils.Constants.TABLE_NAME


@Entity(tableName = TABLE_NAME)
data class NewsEntity(
    @PrimaryKey(autoGenerate = false)
    val articleId: String,
    val title: String?,
    val content: String?,
    val description: String?,
    val imageUri: String?,
    val category: String?,
    val sourceId: String?,
    val isFavourite: Boolean = false
)

fun NewsEntity.toNews(): News = News(
    articleId = articleId,
    description = description,
    title = title,
    imageUri = imageUri,
    content = content,
    category = category,
    sourceId = sourceId,
    isFavourite = isFavourite
)
