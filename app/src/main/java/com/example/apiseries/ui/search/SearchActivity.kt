package com.example.apiseries.ui.search

import com.example.apiseries.R
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.SearchView
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apiseries.ui.results.SearchResultsActivity
import com.example.apiseries.data.local.AppDatabase
import com.example.apiseries.databinding.ActivitySearchBinding
import com.example.apiseries.model.ShowSearchResponse
import com.example.apiseries.data.remote.ApiResult
import com.example.apiseries.data.remote.RetrofitClient
import com.example.apiseries.repository.ShowRepository

class SearchActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchBinding
    private lateinit var mainAdapter: SearchHistoryAdapter

    private var showsData: ShowSearchResponse? = null

    private val viewModel: SearchViewModel by viewModels {
        val repository = ShowRepository(
            RetrofitClient.showApi,
            AppDatabase.getDatabase(applicationContext).showDao()
        )

        SearchViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initRecyclerView()
        initObservers()
        initListeners()
    }

    private fun initRecyclerView() {
        mainAdapter = SearchHistoryAdapter(emptyList()) { item ->
            binding.searchView.setQuery(item.title, true)
        }

        binding.mainRV.layoutManager = LinearLayoutManager(this)
        binding.mainRV.adapter = mainAdapter
    }

    private fun initObservers() {
        viewModel.searchHistory.observe(this) { history ->
            mainAdapter.updateData(history)
        }

        viewModel.showResponse.observe(this) { result ->
            when (result) {
                is ApiResult.Loading -> {
                    showsData = null
                    binding.loadingTV.visibility = View.VISIBLE
                    binding.btnSeeResults.visibility = View.GONE
                }

                is ApiResult.Success -> {
                    showsData = result.data
                    binding.loadingTV.visibility = View.GONE
                    binding.btnSeeResults.visibility = View.VISIBLE
                }

                is ApiResult.Error -> {
                    showsData = null
                    binding.loadingTV.visibility = View.GONE
                    binding.btnSeeResults.visibility = View.GONE

                    showErrorDialog(result.message)
                }
            }
        }
    }

    private fun initListeners() {
        binding.searchView.setOnQueryTextListener(
            object : SearchView.OnQueryTextListener {

                override fun onQueryTextSubmit(query: String?): Boolean {
                    if (!query.isNullOrBlank()) {
                        viewModel.getData(query)
                        hideKeyboard()
                        binding.searchView.clearFocus()
                    }

                    return true
                }

                override fun onQueryTextChange(newText: String?): Boolean {
                    return true
                }
            }
        )

        binding.btnSeeResults.setOnClickListener {
            openShowList()
        }
    }

    private fun openShowList() {
        val data = showsData ?: return

        val intent = Intent(this, SearchResultsActivity::class.java).apply {
            putParcelableArrayListExtra("SHOWS_DATA", ArrayList(data))
        }

        startActivity(intent)
    }

    private fun showErrorDialog(message: String) {
        AlertDialog.Builder(this)
            .setTitle(R.string.error_title)
            .setMessage(message)
            .setPositiveButton(R.string.ok, null)
            .show()
    }

    private fun hideKeyboard() {
        val view = currentFocus ?: return

        val imm = getSystemService(INPUT_METHOD_SERVICE)
                as InputMethodManager

        imm.hideSoftInputFromWindow(view.windowToken, 0)
    }
}