package com.healthcare.companion.fragments

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.healthcare.companion.R
import com.healthcare.companion.databinding.FragmentEmergencyBinding
import com.healthcare.companion.viewmodels.EmergencyViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class EmergencyFragment : Fragment() {
    
    private var _binding: FragmentEmergencyBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: EmergencyViewModel by viewModels()
    
    private val cameraPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            openCamera()
        } else {
            Toast.makeText(context, getString(R.string.camera_permission_required), Toast.LENGTH_LONG).show()
        }
    }
    
    private val locationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            checkCameraPermission()
        } else {
            Toast.makeText(context, getString(R.string.location_permission_required), Toast.LENGTH_LONG).show()
        }
    }
    
    private val cameraLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        bitmap?.let { capturedImage ->
            sendEmergencyAlert(capturedImage)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEmergencyBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupUI()
        observeViewModel()
    }
    
    private fun setupUI() {
        binding.btnCaptureAccident.setOnClickListener {
            checkLocationPermission()
        }
        
        binding.btnCallEmergency.setOnClickListener {
            viewModel.callEmergencyServices()
        }
        
        binding.btnRetry.setOnClickListener {
            binding.groupResults.visibility = View.GONE
            binding.groupCapture.visibility = View.VISIBLE
        }
    }
    
    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                when (state) {
                    is EmergencyViewModel.EmergencyState.Loading -> {
                        showLoading(true)
                    }
                    is EmergencyViewModel.EmergencyState.Success -> {
                        showLoading(false)
                        showSuccess(state.message)
                    }
                    is EmergencyViewModel.EmergencyState.Error -> {
                        showLoading(false)
                        showError(state.message)
                    }
                    is EmergencyViewModel.EmergencyState.Idle -> {
                        showLoading(false)
                    }
                }
            }
        }
    }
    
    private fun checkLocationPermission() {
        when {
            ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED -> {
                checkCameraPermission()
            }
            else -> {
                locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            }
        }
    }
    
    private fun checkCameraPermission() {
        when {
            ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED -> {
                openCamera()
            }
            else -> {
                cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
            }
        }
    }
    
    private fun openCamera() {
        cameraLauncher.launch(null)
    }
    
    private fun sendEmergencyAlert(bitmap: Bitmap) {
        viewModel.sendEmergencyAlert(bitmap)
    }
    
    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.btnCaptureAccident.isEnabled = !show
        binding.btnCallEmergency.isEnabled = !show
    }
    
    private fun showSuccess(message: String) {
        binding.groupCapture.visibility = View.GONE
        binding.groupResults.visibility = View.VISIBLE
        
        binding.tvStatus.text = message
        binding.tvStatus.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.holo_green_dark))
    }
    
    private fun showError(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
