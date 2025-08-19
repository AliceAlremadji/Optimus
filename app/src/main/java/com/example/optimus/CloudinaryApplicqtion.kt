package com.example.optimus

import android.app.Application
import com.cloudinary.android.MediaManager

class CloudinaryApplication:Application() {
    override fun onCreate() {
        super.onCreate()

        val config = HashMap<String, String>()
        config["cloud_name"] = "djthvyvhe"
        config["api_key"] = "252424415834175"
        config["api_secret"] = "MsAn9qfpLEcUhUhRNRTX8u58efk"

        MediaManager.init(this, config)
    }
}