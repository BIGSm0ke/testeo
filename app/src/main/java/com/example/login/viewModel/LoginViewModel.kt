package com.example.login.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.login.util.PreferencesManager
import kotlinx.coroutines.flow.SharingStarted
//import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LoginViewModel(app: Application) : AndroidViewModel(app){
    private val prefs = PreferencesManager(app)

    val isLoggedIn = prefs.isLoggedInFlow.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(), false
    )

    fun loginSuccess(){
        viewModelScope.launch {
            prefs.setLoggedIn(true)
        }
    }

    fun logout(){
        viewModelScope.launch {
            prefs.setLoggedIn(false)
        }
    }
}