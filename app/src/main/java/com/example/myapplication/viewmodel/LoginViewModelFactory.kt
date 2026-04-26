package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.Factory
import com.example.myapplication.data.datastore.UserpreferencesRepository

class LoginViewModelFactory(
    private val repo: UserpreferencesRepository
) : Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return loginviewmodel(repo) as T
    }
}