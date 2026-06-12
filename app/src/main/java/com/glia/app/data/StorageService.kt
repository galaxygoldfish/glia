package com.glia.app.data

interface StorageService {
    fun isOnboardingComplete(): Boolean
    fun setOnboardingComplete(complete: Boolean)
}
