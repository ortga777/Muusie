package com.example.mobile

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.mobile.databinding.ActivityMainBinding
import com.example.mobile.ui.fragment.DownloadFragment
import com.example.mobile.ui.fragment.LibraryFragment
import com.example.mobile.ui.fragment.PlayerFragment
import com.example.mobile.ui.fragment.PlaylistsFragment

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupBottomNavigation()
        
        // Mostrar PlayerFragment como padrão
        if (savedInstanceState == null) {
            replaceFragment(PlayerFragment())
        }
    }
    
    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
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
