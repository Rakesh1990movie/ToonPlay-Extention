package com.example.toonplay

import android.content.Context
import com.lagradost.cloudstream3.plugins.CloudstreamPlugin
import com.lagradost.cloudstream3.plugins.Plugin

@CloudstreamPlugin
class ToonPlayPlugin : Plugin() {
    override fun load(context: Context) {
        registerMainAPI(ToonPlayProvider())
    }
}
