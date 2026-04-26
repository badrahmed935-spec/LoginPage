package com.example.myapplication.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserpreferencesRepository (val context: Context){
    suspend fun saveUser(username : String,password : String){
        context.dataStore.edit { preferences ->
            preferences[USERNAME_KEY]=username
            preferences[PASSWORD_KEY]=password
        }
    }
     fun getUsername (): Flow<String>{
        return  context.dataStore.data.map { pref ->
            pref[USERNAME_KEY] ?: "Guest"
        }
    }
     fun getPassword (): Flow<String>{
        return  context.dataStore.data.map { pref ->
            pref[PASSWORD_KEY] ?: "1234"
        }
    }
}