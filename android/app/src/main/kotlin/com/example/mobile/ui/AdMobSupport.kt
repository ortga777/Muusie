package com.example.mobile.ui

import androidx.fragment.app.Fragment
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView

fun Fragment.loadBannerAd(adView: AdView) {
    adView.loadAd(AdRequest.Builder().build())
}

