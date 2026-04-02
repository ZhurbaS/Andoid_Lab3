package com.example.lab3_variant4

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels

class HistoryFragment : Fragment(R.layout.fragment_history) {

    private val viewModel: SharedViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvContent: TextView = view.findViewById(R.id.tvHistoryContent)
        val btnBack: Button = view.findViewById(R.id.btnBack)
        val btnClear: Button = view.findViewById(R.id.btnClearHistory)

        tvContent.text = viewModel.getHistory()

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        btnClear.setOnClickListener {
            viewModel.clearHistory()
            tvContent.text = "Історія порожня"
        }
    }
}