package uz.mrsolijon.newsapp.ui.onboard.welcome

import uz.mrsolijon.newsapp.R
import uz.mrsolijon.newsapp.databinding.FragmentWelcomeBinding
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController



class WelcomeFragment : Fragment(R.layout.fragment_welcome) {

    private var _binding: FragmentWelcomeBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        _binding = FragmentWelcomeBinding.bind(view)

        binding.btnStarted.setOnClickListener {
            findNavController().navigate(R.id.action_welcomeFragment_to_favouriteTopicsFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}