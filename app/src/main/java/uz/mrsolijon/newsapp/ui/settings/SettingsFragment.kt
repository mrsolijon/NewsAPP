package uz.mrsolijon.newsapp.ui.settings

import uz.mrsolijon.newsapp.R
import uz.mrsolijon.newsapp.data.local.preferences.NewsPreferences
import uz.mrsolijon.newsapp.databinding.FragmentSettingsBinding
import uz.mrsolijon.newsapp.utils.Constants.DARK_MODE
import uz.mrsolijon.newsapp.utils.Constants.LIGHT_MODE
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject



@AndroidEntryPoint
class SettingsFragment : Fragment(R.layout.fragment_settings) {

    private var _binding: FragmentSettingsBinding? = null

    private val binding get() = _binding!!

    @Inject
    lateinit var preferences: NewsPreferences


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        _binding = FragmentSettingsBinding.bind(view)

        binding.btnLanguage.setOnClickListener {
            findNavController().navigate(R.id.action_settingsFragment_to_languageFragment)
        }

        binding.switchTheme.isChecked = preferences.theme

        binding.switchTheme.setOnCheckedChangeListener { _, isChecked ->
            binding.switchTheme.text = updateThemeTitle(isChecked)
            updateTheme(isChecked)
        }
    }

    private fun updateThemeTitle(boolean: Boolean): String {
        return if (boolean) {
            getString(R.string.text_dark_mode)
        } else {
            getString(R.string.text_light_mode)
        }
    }

    private fun updateTheme(isDarkMode: Boolean) {
        val theme = if (isDarkMode) {
            DARK_MODE
        } else {
            LIGHT_MODE
        }
        AppCompatDelegate.setDefaultNightMode(theme)
        preferences.theme = isDarkMode
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}