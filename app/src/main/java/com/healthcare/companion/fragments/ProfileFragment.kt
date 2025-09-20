package com.healthcare.companion.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.healthcare.companion.R
import com.healthcare.companion.databinding.FragmentProfileBinding
import com.healthcare.companion.viewmodels.ProfileViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProfileFragment : Fragment() {
    
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: ProfileViewModel by viewModels()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupUI()
        observeViewModel()
    }
    
    private fun setupUI() {
        binding.btnEditProfile.setOnClickListener {
            // Navigate to edit profile screen
        }
        
        binding.btnSettings.setOnClickListener {
            // Navigate to settings screen
        }
        
        binding.btnEmergencyContacts.setOnClickListener {
            // Navigate to emergency contacts screen
        }
        
        binding.btnMedicalHistory.setOnClickListener {
            // Navigate to medical history screen
        }
    }
    
    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.userProfile.collect { profile ->
                profile?.let {
                    binding.tvUserName.text = it.name
                    binding.tvUserEmail.text = it.email
                    binding.tvUserPhone.text = it.phone
                    binding.tvUserAge.text = "Age: ${it.age}"
                    binding.tvUserBloodType.text = "Blood Type: ${it.bloodType}"
                }
            }
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

