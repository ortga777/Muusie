package com.example.mobile.util

import android.app.Activity
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView

object AdMobBanner {
    fun loadBanner(activity: Activity, adView: AdView) {
        // Recomendado: chamar o Mobile Ads SDK primeiro (feito em Activity)
        adView.loadAd(AdRequest.Builder().build())
    }
}

