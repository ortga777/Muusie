package com.example.mobile

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.mobile.databinding.ActivityMainBinding
import com.example.mobile.ui.fragment.AuthFragment
import com.example.mobile.ui.fragment.DownloadFragment
import com.example.mobile.ui.fragment.LibraryFragment
import com.example.mobile.ui.fragment.PlayerFragment
import com.example.mobile.ui.fragment.PlaylistsFragment

import com.google.android.gms.ads.MobileAds


class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Inicializa o SDK do AdMob
        MobileAds.initialize(this) {}

        setupBottomNavigation()

        // Mostrar tela de autenticação como padrão se não houver token
        if (savedInstanceState == null) {
            val token = com.example.mobile.service.AuthTokenStore(this).getToken()
            if (token.isNullOrBlank()) {
                replaceFragment(AuthFragment())
            } else {
                replaceFragment(PlayerFragment())
            }
        }


    }
    
    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            val token = com.example.mobile.service.AuthTokenStore(this).getToken()
            val hasAuth = !token.isNullOrBlank()

            if (!hasAuth) {
                replaceFragment(AuthFragment())
                return@setOnItemSelectedListener true
            }

            when (item.itemId) {
                R.id.player -> replaceFragment(PlayerFragment())
                R.id.library -> replaceFragment(LibraryFragment())
                R.id.download -> replaceFragment(DownloadFragment())
                R.id.playlists -> replaceFragment(PlaylistsFragment())
            }
            true
        }

    }
    
    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
