package com.example.mobile.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.mobile.R
import com.example.mobile.databinding.FragmentPlayerBinding
import com.example.mobile.ui.AdMobSupportKt.loadBannerAd
import com.example.mobile.viewmodel.PlayerViewModel
import com.google.android.gms.ads.AdView
import kotlinx.coroutines.launch


class PlayerFragment : Fragment() {
    
    private var _binding: FragmentPlayerBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var viewModel: PlayerViewModel

    private fun initAdMob() {
        val adView: AdView? = try {
            binding.adMobBanner
        } catch (_: Exception) {
            null
        }

        adView?.let { loadBannerAd(it) }
    }
    
    override fun onCreateView(

        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlayerBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupUI()
        initAdMob()
        observeViewModel()

    }
    
    private fun setupUI() {
        binding.btnPlayPause.setOnClickListener {
            if (viewModel.isPlaying.value) {
                viewModel.pause()
            } else {
                viewModel.play()
            }
        }
        
        binding.btnNext.setOnClickListener {
            viewModel.playNext()
        }
        
        binding.btnPrevious.setOnClickListener {
            viewModel.playPrevious()
        }
        
        binding.progressBar.setOnSeekBarChangeListener(
            object : android.widget.SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: android.widget.SeekBar?, progress: Int, fromUser: Boolean) {
                    if (fromUser) {
                        val duration = viewModel.duration.value
                        val newPosition = (progress * duration / 100)
                        viewModel.seekTo(newPosition)
                    }
                }
                
                override fun onStartTrackingTouch(seekBar: android.widget.SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: android.widget.SeekBar?) {}
            }
        )
        
        binding.volumeBar.setOnSeekBarChangeListener(
            object : android.widget.SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: android.widget.SeekBar?, progress: Int, fromUser: Boolean) {
                    if (fromUser) {
                        viewModel.setVolume(progress / 100f)
                    }
                }
                
                override fun onStartTrackingTouch(seekBar: android.widget.SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: android.widget.SeekBar?) {}
            }
        )
    }
    
    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.currentMusic.collect { music ->
                binding.songTitle.text = music?.title ?: "Nenhuma música"
                binding.artistName.text = music?.artist ?: "Desconhecido"
            }
        }
        
        lifecycleScope.launch {
            viewModel.isPlaying.collect { isPlaying ->
                binding.btnPlayPause.setImageResource(
                    if (isPlaying) android.R.drawable.ic_media_pause
                    else android.R.drawable.ic_media_play
                )
            }
        }
        
        lifecycleScope.launch {
            viewModel.currentPosition.collect { position ->
                binding.currentTime.text = formatTime(position)
                val duration = viewModel.duration.value
                if (duration > 0) {
                    binding.progressBar.progress = (position * 100 / duration).toInt()
                }
            }
        }
        
        lifecycleScope.launch {
            viewModel.duration.collect { duration ->
                binding.duration.text = formatTime(duration)
            }
        }
    }
    
    private fun formatTime(milliseconds: Long): String {
        val seconds = milliseconds / 1000
        val minutes = seconds / 60
        val secs = seconds % 60
        return String.format("%d:%02d", minutes, secs)
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
