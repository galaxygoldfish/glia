package com.glia.app.viewmodel

import androidx.lifecycle.ViewModel
import com.glia.app.data.StorageService
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class WelcomeViewModel @Inject constructor(
    private val storageService: StorageService
) : ViewModel() {

    fun onStartClicked(onNavigateToHome: () -> Unit) {
        storageService.setOnboardingComplete(true)
        onNavigateToHome()
    }
}