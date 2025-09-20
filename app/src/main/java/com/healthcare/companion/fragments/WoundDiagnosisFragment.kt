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
import com.healthcare.companion.databinding.FragmentWoundDiagnosisBinding
import com.healthcare.companion.viewmodels.WoundDiagnosisViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class WoundDiagnosisFragment : Fragment() {
    
    private var _binding: FragmentWoundDiagnosisBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: WoundDiagnosisViewModel by viewModels()
    
    private val cameraPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            openCamera()
        } else {
            Toast.makeText(context, getString(R.string.camera_permission_required), Toast.LENGTH_LONG).show()
        }
    }
    
    private val cameraLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        bitmap?.let { capturedImage ->
            analyzeWound(capturedImage)
        }
    }
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWoundDiagnosisBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupUI()
        observeViewModel()
    }
    
    private fun setupUI() {
        binding.btnCaptureWound.setOnClickListener {
            checkCameraPermission()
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
                    is WoundDiagnosisViewModel.WoundDiagnosisState.Loading -> {
                        showLoading(true)
                    }
                    is WoundDiagnosisViewModel.WoundDiagnosisState.Success -> {
                        showLoading(false)
                        showResults(state.woundType, state.medicineRecommendations, state.ayurvedicRemedies)
                    }
                    is WoundDiagnosisViewModel.WoundDiagnosisState.Error -> {
                        showLoading(false)
                        showError(state.message)
                    }
                    is WoundDiagnosisViewModel.WoundDiagnosisState.Idle -> {
                        showLoading(false)
                    }
                }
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
    
    private fun analyzeWound(bitmap: Bitmap) {
        viewModel.analyzeWound(bitmap)
    }
    
    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.btnCaptureWound.isEnabled = !show
    }
    
    private fun showResults(woundType: String, medicines: List<String>, ayurvedicRemedies: List<String>) {
        binding.groupCapture.visibility = View.GONE
        binding.groupResults.visibility = View.VISIBLE
        
        binding.tvWoundType.text = getString(R.string.wound_type, woundType)
        
        // Display medicine recommendations
        val medicineText = medicines.joinToString("\n• ", "• ")
        binding.tvMedicineRecommendations.text = medicineText
        
        // Display Ayurvedic remedies
        val ayurvedicText = ayurvedicRemedies.joinToString("\n• ", "• ")
        binding.tvAyurvedicRemedies.text = ayurvedicText
    }
    
    private fun showError(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

