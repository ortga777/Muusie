package com.example.mobile.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mobile.R
import com.example.mobile.databinding.FragmentPlaylistsBinding
import com.example.mobile.viewmodel.PlaylistViewModel
import kotlinx.coroutines.launch

class PlaylistsFragment : Fragment() {
    
    private var _binding: FragmentPlaylistsBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var viewModel: PlaylistViewModel
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlaylistsBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupUI()
        observeViewModel()
    }
    
    private fun setupUI() {
        binding.playlistList.layoutManager = LinearLayoutManager(context)
        
        binding.btnCreatePlaylist.setOnClickListener {
            createPlaylist()
        }
    }
    
    private fun createPlaylist() {
        // TODO: Mostrar diálogo para criar playlist
    }
    
    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.allPlaylists.collect { playlists ->
                if (playlists.isEmpty()) {
                    binding.emptyText.visibility = View.VISIBLE
                    binding.playlistList.visibility = View.GONE
                } else {
                    binding.emptyText.visibility = View.GONE
                    binding.playlistList.visibility = View.VISIBLE
                    // TODO: Configurar adapter
                }
            }
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
