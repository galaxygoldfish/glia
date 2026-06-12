package com.glia.app.data

import com.tencent.mmkv.MMKV
import javax.inject.Inject

class MMKVStorageService @Inject constructor() : StorageService {
    private val mmkv = MMKV.defaultMMKV()

    override fun isOnboardingComplete(): Boolean {
        return mmkv.decodeBool(KEY_ONBOARDING_COMPLETE, false)
    }

    override fun setOnboardingComplete(complete: Boolean) {
        mmkv.encode(KEY_ONBOARDING_COMPLETE, complete)
    }

    companion object {
        private const val KEY_ONBOARDING_COMPLETE = "onboarding_complete"
    }
}
