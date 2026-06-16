package com.example.mobile.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.mobile.databinding.FragmentAuthBinding
import com.example.mobile.model.LoginRequest
import com.example.mobile.model.RegisterRequest
import com.example.mobile.service.ApiClient
import com.example.mobile.service.AuthTokenStore
import kotlinx.coroutines.launch

class AuthFragment : Fragment() {

    private var _binding: FragmentAuthBinding? = null
    private val binding get() = _binding!!

    private lateinit var tokenStore: AuthTokenStore

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAuthBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tokenStore = AuthTokenStore(requireContext())

        binding.buttonLogin.setOnClickListener {
            val email = binding.editEmail.text?.toString().orEmpty()
            val password = binding.editPassword.text?.toString().orEmpty()

            if (email.isBlank() || password.isBlank()) return@setOnClickListener

            lifecycleScope.launch {
                try {
                    val api = ApiClient.getBackendApi(requireContext())
                    val response = api.login(LoginRequest(email, password))
                    tokenStore.setToken(response.token)

                    // Após login, ir para a tela principal
                    parentFragmentManager.beginTransaction()
                        .replace(com.example.mobile.R.id.fragmentContainer, com.example.mobile.ui.fragment.PlayerFragment())
                        .commit()

                } catch (_: Exception) {
                    // TODO: show error UI
                }
            }
        }

        binding.buttonRegister.setOnClickListener {
            val username = binding.editUsername.text?.toString().orEmpty()
            val email = binding.editEmail.text?.toString().orEmpty()
            val password = binding.editPassword.text?.toString().orEmpty()

            if (username.isBlank() || email.isBlank() || password.isBlank()) return@setOnClickListener

            lifecycleScope.launch {
                try {
                    val api = ApiClient.getBackendApi(requireContext())
                    api.register(RegisterRequest(username, email, password))
                    // após registrar, o usuário pode fazer login
                } catch (_: Exception) {
                    // TODO: show error UI
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

