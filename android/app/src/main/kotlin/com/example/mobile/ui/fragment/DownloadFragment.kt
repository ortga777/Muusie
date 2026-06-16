package com.example.mobile.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mobile.R
import com.example.mobile.databinding.FragmentDownloadBinding
import com.example.mobile.viewmodel.MusicViewModel
import kotlinx.coroutines.launch

class DownloadFragment : Fragment() {
    
    private var _binding: FragmentDownloadBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var viewModel: MusicViewModel
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDownloadBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupUI()
        observeViewModel()
    }
    
    private fun setupUI() {
        binding.youtubeVideoList.layoutManager = LinearLayoutManager(context)
        
        binding.btnSearch.setOnClickListener {
            val query = binding.youtubeSearchInput.text.toString()
            if (query.isNotEmpty()) {
                searchYoutube(query)
            }
        }
    }
    
    private fun searchYoutube(query: String) {
        binding.loadingIndicator.visibility = View.VISIBLE
        // TODO: Implementar busca no YouTube
        binding.loadingIndicator.visibility = View.GONE
    }
    
    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.downloadProgress.collect { progress ->
                // TODO: Atualizar UI com progresso
            }
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
