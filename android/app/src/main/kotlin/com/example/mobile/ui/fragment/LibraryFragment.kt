package com.example.mobile.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mobile.R
import com.example.mobile.databinding.FragmentLibraryBinding
import com.example.mobile.viewmodel.MusicViewModel
import kotlinx.coroutines.launch

class LibraryFragment : Fragment() {
    
    private var _binding: FragmentLibraryBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var viewModel: MusicViewModel
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLibraryBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupUI()
        observeViewModel()
    }
    
    private fun setupUI() {
        binding.musicList.layoutManager = LinearLayoutManager(context)
        
        binding.searchView.editText.setOnTextChangedListener { text ->
            viewModel.setSearchQuery(text.toString())
        }
    }
    
    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.searchResults.collect { musics ->
                if (musics.isEmpty()) {
                    binding.emptyText.visibility = View.VISIBLE
                    binding.musicList.visibility = View.GONE
                } else {
                    binding.emptyText.visibility = View.GONE
                    binding.musicList.visibility = View.VISIBLE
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
