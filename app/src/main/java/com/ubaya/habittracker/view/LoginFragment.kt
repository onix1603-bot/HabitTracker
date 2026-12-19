package com.ubaya.habittracker.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.ubaya.habittracker.R
import com.ubaya.habittracker.databinding.FragmentLoginBinding
import com.ubaya.habittracker.viewmodel.LoginViewModel

class LoginFragment : Fragment() {
    private lateinit var binding: FragmentLoginBinding
    private lateinit var viewModel: LoginViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[LoginViewModel::class.java]

        binding.btnLogin.setOnClickListener {
            val username = binding.editUsername.text.toString().trim()
            val password = binding.editPassword.text.toString()
            if (username.isEmpty() || password.isEmpty()) {
                binding.txtLoginError.text = "Username and password are required"
                binding.txtLoginError.visibility = View.VISIBLE
            } else {
                viewModel.login(username, password)
            }
        }

        observeViewModel()

        viewModel.checkSession()
    }

    private fun observeViewModel() {
        viewModel.sessionLD.observe(viewLifecycleOwner, Observer { hasSession ->
            if (hasSession) {
                goToDashboard()
            } else {
                binding.cardLogin.visibility = View.VISIBLE
            }
        })

        viewModel.loginResultLD.observe(viewLifecycleOwner, Observer { success ->
            if (success) {
                goToDashboard()
            } else {
                binding.txtLoginError.text = "Invalid username or password"
                binding.txtLoginError.visibility = View.VISIBLE
            }
        })
    }

    private fun goToDashboard() {
        findNavController().navigate(R.id.actionDashboardFragment)
    }
}
