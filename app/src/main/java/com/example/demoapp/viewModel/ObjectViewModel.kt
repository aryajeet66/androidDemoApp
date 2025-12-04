package com.example.demoapp.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.demoapp.model.UserData
import com.example.demoapp.repository.ObjectRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ObjectViewModel(
    private val repository: ObjectRepository
): ViewModel() {
    //used when no db/cache
//    private val _objects = MutableStateFlow<List<UserData>>(emptyList())
//    val objects: StateFlow<List<UserData>> = _objects


    //very imp understand this well
    val objects :StateFlow<List<UserData>> = repository.objects.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    ) //explain this entire assignment

    fun loadObjects(){
        viewModelScope.launch {
            try {
                repository.refreshObjects()
                //_objects.value = RetrofitObject.api.getObjects()
            } catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
}