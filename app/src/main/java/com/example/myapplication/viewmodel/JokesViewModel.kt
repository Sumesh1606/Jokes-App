package com.example.myapplication.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.data.Jokes
import kotlinx.coroutines.launch

class JokesViewModel : ViewModel(){
    val repository = JokesRepository()

    val categoriesLiveData = MutableLiveData<List<String>>()
    val jokesLiveData = MutableLiveData<Jokes>()

    fun loadCategories(){
        viewModelScope.launch {
            val response = repository.getCategories()
            categoriesLiveData.postValue(response)
        }
    }

    fun loadJoke(category: String){
        viewModelScope.launch {
            val response = repository.getCategoryJoke(category)
            jokesLiveData.postValue(response)
        }
    }

}