package com.example.apiseries.ui.detail

import com.example.apiseries.R
import com.example.apiseries.ui.common.ShowFormatter
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.BundleCompat
import androidx.core.text.HtmlCompat
import androidx.fragment.app.Fragment
import com.example.apiseries.databinding.FragmentShowDetailBinding
import com.example.apiseries.model.ShowSearchResult
import com.squareup.picasso.Picasso

class ShowDetailFragment : Fragment() {

    private var _binding: FragmentShowDetailBinding? = null
    private val binding get() = requireNotNull(_binding)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentShowDetailBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        initData()
        initListeners()
    }

    private fun initData() {
        val show = arguments?.let {
            BundleCompat.getParcelable(
                it,
                SHOW_DETAIL,
                ShowSearchResult::class.java
            )
        }

        displayShowDetails(show)
    }

    private fun initListeners() {
        binding.backBtn.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun displayShowDetails(item: ShowSearchResult?) {
        val show = item?.show
        val formatter = ShowFormatter(requireContext())

        binding.showTitle.text = formatter.formatTitle(show)
        binding.showMetadata.text = formatter.formatMetadata(show)
        binding.showRating.text = formatter.formatRating(show)
        binding.showGenres.text = formatter.formatGenres(show)
        binding.showStatus.text = formatter.formatStatus(show)

        val summary = show?.summary

        binding.showDescription.text =
            if (summary.isNullOrBlank()) {
                getString(R.string.no_description)
            } else {
                HtmlCompat.fromHtml(
                    summary,
                    HtmlCompat.FROM_HTML_MODE_COMPACT
                )
            }

        val unknown = getString(R.string.unknown)

        binding.showInformation.text = buildString {
            appendLine(
                getString(
                    R.string.show_premiere,
                    show?.premiered ?: unknown
                )
            )

            appendLine(
                getString(
                    R.string.show_ended,
                    show?.ended ?: getString(R.string.not_available)
                )
            )

            appendLine(
                getString(
                    R.string.show_language,
                    formatter.formatLanguage(show)
                )
            )

            appendLine(
                getString(
                    R.string.show_status,
                    show?.status ?: unknown
                )
            )

            append(
                getString(
                    R.string.show_type,
                    show?.type ?: unknown
                )
            )
        }

        loadImage(show?.image?.original ?: show?.image?.medium)
    }

    private fun loadImage(imageUrl: String?) {
        val fallback = android.R.drawable.ic_menu_gallery

        Picasso.get().cancelRequest(binding.showImage)

        if (!imageUrl.isNullOrBlank()) {
            Picasso.get()
                .load(imageUrl)
                .placeholder(fallback)
                .error(fallback)
                .into(binding.showImage)
        } else {
            binding.showImage.setImageResource(fallback)
        }
    }

    override fun onDestroyView() {
        Picasso.get().cancelRequest(binding.showImage)

        super.onDestroyView()
        _binding = null
    }

    companion object {

        private const val SHOW_DETAIL = "SHOW_DETAIL"

        fun newInstance(
            show: ShowSearchResult
        ): ShowDetailFragment {
            return ShowDetailFragment().apply {
                arguments = Bundle().apply {
                    putParcelable(SHOW_DETAIL, show)
                }
            }
        }
    }
}