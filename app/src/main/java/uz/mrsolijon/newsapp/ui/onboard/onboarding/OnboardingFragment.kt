package uz.mrsolijon.newsapp.ui.onboard.onboarding

import uz.mrsolijon.newsapp.R
import uz.mrsolijon.newsapp.databinding.FragmentOnboardingBinding
import uz.mrsolijon.newsapp.ui.adapters.OnboardingAdapter
import uz.mrsolijon.newsapp.ui.onboard.onboarding.transformer.CardTransformer
import uz.mrsolijon.newsapp.ui.onboard.onboarding.transformer.HorizontalMarginItemDecoration
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.tabs.TabLayoutMediator



class OnboardingFragment : Fragment(R.layout.fragment_onboarding) {
    private var _binding: FragmentOnboardingBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        _binding = FragmentOnboardingBinding.bind(view)

        configurePagerWithTab()

        binding.btnNext.setOnClickListener {
            findNavController().navigate(R.id.action_onboardingFragment_to_welcomeFragment)
        }
    }

    private fun configurePagerWithTab() = with(binding) {
        val onboardingAdapter = OnboardingAdapter()
        viewPager.adapter = onboardingAdapter
        TabLayoutMediator(
            tab, viewPager
        ) { _, _ -> }.attach()
        viewPager.setPageTransformer(CardTransformer(requireContext()))
        val itemDecoration = HorizontalMarginItemDecoration(
            requireContext(), R.dimen.horizontal_margin_pager
        )
        viewPager.addItemDecoration(itemDecoration)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun getImages() = arrayListOf(
            R.drawable.content,
            R.drawable.online_article,
            R.drawable.online_everywhere,
            R.drawable.mobile_life,
            R.drawable.mobile_devices
        )
    }

}