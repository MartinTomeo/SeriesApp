package com.example.apiseries.ui.results

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apiseries.R
import com.example.apiseries.databinding.ActivitySearchResultsBinding
import com.example.apiseries.model.ShowSearchResult
import com.example.apiseries.ui.detail.ShowDetailFragment

class SearchResultsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchResultsBinding
    private lateinit var showListAdapter: ShowAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySearchResultsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initRecyclerView()
        initListeners()
        updateLayoutVisibility()
    }

    private fun initRecyclerView() {
        val showsData = IntentCompat.getParcelableArrayListExtra(
            intent,
            "SHOWS_DATA",
            ShowSearchResult::class.java
        )

        if (showsData.isNullOrEmpty()) {
            showErrorDialog()
            return
        }

        showListAdapter = ShowAdapter(showsData) { show ->
            openShowDetail(show)
        }

        binding.showListRV.layoutManager = LinearLayoutManager(this)
        binding.showListRV.adapter = showListAdapter
    }

    private fun initListeners() {
        binding.backBtn.setOnClickListener {
            finish()
        }

        supportFragmentManager.addOnBackStackChangedListener {
            updateLayoutVisibility()
        }
    }

    private fun openShowDetail(show: ShowSearchResult) {
        if (supportFragmentManager.backStackEntryCount > 0) return

        val fragment = ShowDetailFragment.newInstance(show)

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun updateLayoutVisibility() {
        val isDetailVisible =
            supportFragmentManager.backStackEntryCount > 0

        binding.showListUI.visibility =
            if (isDetailVisible) View.GONE else View.VISIBLE
    }

    private fun showErrorDialog() {
        AlertDialog.Builder(this)
            .setTitle(R.string.error_title)
            .setMessage(R.string.no_search_results)
            .setCancelable(false)
            .setPositiveButton(R.string.ok) { _, _ ->
                finish()
            }
            .show()
    }
}