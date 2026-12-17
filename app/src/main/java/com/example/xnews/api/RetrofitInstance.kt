package com.example.xnews.api

import android.content.Context
import android.content.Intent
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.xnews.models.NewsResponse
import com.example.xnews.util.Constants.Companion.BASE_URL
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import androidx.core.net.toUri
import com.example.xnews.models.NewsItem
import com.example.xnews.util.Constants.Companion.QUERY_PARE_SIZE

class RetrofitInstance {
    companion object{
        private val retrofit by lazy {
            val logging = HttpLoggingInterceptor()
            logging.setLevel(HttpLoggingInterceptor.Level.BODY)
            val client = OkHttpClient.Builder()
                .addInterceptor(logging)
                .build()

            Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .client(client)
                .build()
        }
        val api: NewsApi by lazy {
            retrofit.create(NewsApi::class.java)
        }
    }
}


class NewsViewModel : ViewModel() {
    val headlines = MutableLiveData<NewsResponse>()
    var pageNumber = 1

    fun loadNews() {
        viewModelScope.launch {
            val response = RetrofitInstance.api.getNews(
                countryCode = "us",
                pageSize = QUERY_PARE_SIZE,
                pageNumber = pageNumber)

            if (response.isSuccessful) {
                headlines.postValue(response.body())
            }
        }
    }

    fun getCategoryNews(category: String) {
        viewModelScope.launch {

            val response =
                RetrofitInstance.api.getNewsByCategory(
                    category = category,
                    pageNumber = pageNumber
                )

            if (response.isSuccessful) {
                headlines.postValue(response.body())
            }
        }
    }

    fun searchNews(query: String) {
        viewModelScope.launch {

            val response = RetrofitInstance.api.searchForNews(
                query,
                QUERY_PARE_SIZE,
                1)

            if (response.isSuccessful) {
                headlines.postValue(response.body())
            }
        }
    }

    fun openUrl(context: Context, newsItem: NewsItem) {
        val intent = Intent(
            Intent.ACTION_VIEW,
            newsItem.url.toUri()
        )
        context.startActivity(intent)
    }

    fun nextPage() {
        pageNumber++
        loadNews()
    }

    fun previousPage() {
        pageNumber--
        loadNews()
    }
}