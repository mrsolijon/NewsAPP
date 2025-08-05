package uz.mrsolijon.newsapp.ui.bookmark

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import uz.mrsolijon.newsapp.R
import uz.mrsolijon.newsapp.databinding.FragmentBookmarksBinding
import uz.mrsolijon.newsapp.ui.adapters.NewsAdapter
import uz.mrsolijon.newsapp.utils.extension.UiExtensions.inVisible
import uz.mrsolijon.newsapp.utils.extension.UiExtensions.visible


@AndroidEntryPoint
class BookmarksFragment : Fragment(R.layout.fragment_bookmarks) {

    private var _binding: FragmentBookmarksBinding? = null
    private val binding get() = _binding!!

    private val viewModel: BookmarksViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        _binding = FragmentBookmarksBinding.bind(view)

        configureAdapterList()

        navigateToArticleFragment()

    }

    private fun navigateToArticleFragment() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.actionItemClicked.collect {
                val actionToArticleFragment =
                    BookmarksFragmentDirections.actionBookmarksFragmentToArticleFragment(it)
                findNavController().navigate(actionToArticleFragment)
            }
        }
    }

    private fun configureAdapterList() {
        val adapter = NewsAdapter()
        binding.rvBookmarks.adapter = adapter
        viewModel.favouriteNews
            .flowWithLifecycle(viewLifecycleOwner.lifecycle)
            .distinctUntilChanged()
            .onEach { state ->
                when (state) {
                    BookmarksViewModel.BookmarksState.Empty -> {
                        binding.ltEmptyState.visible()
                        binding.rvBookmarks.inVisible()
                    }

                    is BookmarksViewModel.BookmarksState.Success -> {
                        adapter.submitList(state.data)
                        binding.ltEmptyState.inVisible()
                        binding.rvBookmarks.visible()
                    }
                }
            }.launchIn(viewLifecycleOwner.lifecycleScope)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}