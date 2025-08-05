package uz.mrsolijon.newsapp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import uz.mrsolijon.newsapp.data.local.database.dao.NewsDao
import uz.mrsolijon.newsapp.data.local.database.entity.NewsEntity


@Database(entities = [NewsEntity::class], version = 1, exportSchema = false)
abstract class NewsDatabase : RoomDatabase() {

    abstract fun dao(): NewsDao

}