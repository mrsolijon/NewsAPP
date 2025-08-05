package uz.mrsolijon.newsapp.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import uz.mrsolijon.newsapp.databinding.ItemNewsOnboardingBinding
import uz.mrsolijon.newsapp.ui.onboard.onboarding.OnboardingFragment.Companion.getImages


class OnboardingAdapter : RecyclerView.Adapter<OnboardingAdapter.OnboardingVh>() {

    private val images = getImages()

    class OnboardingVh(private val binding: ItemNewsOnboardingBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun onBind(imageUrl: Int) {
            binding.imageView.setImageResource(imageUrl)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingVh {
        return OnboardingVh(
            ItemNewsOnboardingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun getItemCount() = images.size

    override fun onBindViewHolder(holder: OnboardingVh, position: Int) {
        holder.onBind(images[position])
    }
}