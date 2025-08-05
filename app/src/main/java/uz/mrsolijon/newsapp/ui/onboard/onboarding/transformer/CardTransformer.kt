package uz.mrsolijon.newsapp.ui.onboard.onboarding.transformer

import android.content.Context
import uz.mrsolijon.newsapp.R
import android.view.View
import androidx.viewpager2.widget.ViewPager2
import kotlin.math.abs


class CardTransformer(context: Context) : ViewPager2.PageTransformer {
    private val nextItemVisiblePx =
        context.resources.getDimension(R.dimen.viewpager_next_item_visible)
    private val currentItemHorizontalMarginPx =
        context.resources.getDimension(R.dimen.horizontal_margin_pager)
    private val pageTranslationX = nextItemVisiblePx + currentItemHorizontalMarginPx

    override fun transformPage(page: View, position: Float) {
        page.translationX = -pageTranslationX * position  /*dpHeight/(100)*/
        // Next line scales the item's height. You can remove it if you don't want this effect
        page.scaleY = 1 - (0.12f * abs(position))
        // If you want a fading effect uncomment the next line:
        page.alpha = 0.5f + (1 - abs(position))
    }

}