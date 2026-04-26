package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.datastore.UserpreferencesRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class loginviewmodel (private val repo : UserpreferencesRepository ): ViewModel(){
    val username =repo.getUsername()
        .stateIn(viewModelScope, SharingStarted.Lazily,"Guest")

    val password =repo.getPassword()
        .stateIn(viewModelScope, SharingStarted.Lazily,"1234")

    fun updateUsername (newUsername : String){
        viewModelScope.launch {
            repo.saveUser(newUsername,password.value)
        }
    }
    fun updatePassword (newpassword : String){
        viewModelScope.launch {
            repo.saveUser(username.value,newpassword)
        }
    }


    fun login (username : String,password: String){
        viewModelScope.launch {
            repo.saveUser(username,password)
        }
    }

}