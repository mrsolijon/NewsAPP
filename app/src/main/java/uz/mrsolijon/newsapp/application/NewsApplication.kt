package uz.mrsolijon.newsapp.application

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import dagger.hilt.android.HiltAndroidApp
import logcat.AndroidLogcatLogger
import uz.mrsolijon.newsapp.data.local.preferences.NewsPreferences
import uz.mrsolijon.newsapp.utils.Constants.DARK_MODE
import uz.mrsolijon.newsapp.utils.Constants.LIGHT_MODE
import javax.inject.Inject


@HiltAndroidApp
class NewsApplication : Application() {

    @Inject
    lateinit var preferences: NewsPreferences

    override fun onCreate() {
        super.onCreate()
        AndroidLogcatLogger.installOnDebuggableApp(this)
        if (preferences.theme) {
            AppCompatDelegate.setDefaultNightMode(DARK_MODE)
        } else {
            AppCompatDelegate.setDefaultNightMode(LIGHT_MODE)
        }
    }


}