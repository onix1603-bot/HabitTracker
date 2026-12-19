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
            viewModel.login(
                binding.editUsername.text.toString(),
                binding.editPassword.text.toString()
            )
        }
        observeViewModel()
    }

    private fun observeViewModel() {
        viewModel.loginResultLD.observe(viewLifecycleOwner, Observer { success ->
            if (success) {
                binding.txtLoginError.visibility = View.GONE
                findNavController().navigate(R.id.actionDashboardFragment)
            } else {
                binding.txtLoginError.visibility = View.VISIBLE
            }
        })
    }
}
