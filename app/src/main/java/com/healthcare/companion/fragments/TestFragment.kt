package com.healthcare.companion.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.healthcare.companion.R

class TestFragment : Fragment() {
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_test, container, false)
        
        val textView = view.findViewById<TextView>(R.id.tv_test)
        textView.text = "Healthcare Companion App is Working!"
        
        return view
    }
}
