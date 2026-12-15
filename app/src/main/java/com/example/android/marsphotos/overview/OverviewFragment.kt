/*
 * Copyright (C) 2021 The Android Open Source Project.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


package com.example.android.marsphotos.overview

import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels

class OverviewFragment : Fragment() {

    private val viewModel: OverviewViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val density = resources.displayMetrics.density
        val padding = (16 * density).toInt()

        // Main layout
        val layout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding, padding, padding)
        }

        // API status
        val statusText = TextView(requireContext()).apply {
            textSize = 18f
            text = "Loading Mars data..."
            setPadding(0, 0, 0, padding)
        }

        // JSON display
        val jsonText = TextView(requireContext()).apply {
            textSize = 12f
            typeface = Typeface.MONOSPACE
            setTextIsSelectable(true)
            text = "Waiting for JSON response..."
        }

        // Scrollable JSON container
        val scrollView = ScrollView(requireContext()).apply {
            addView(jsonText)
        }

        layout.addView(statusText)

        layout.addView(
            scrollView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        // Observe API status
        viewModel.status.observe(viewLifecycleOwner) { status ->
            statusText.text = when (status) {
                MarsApiStatus.LOADING -> "Loading Mars data..."
                MarsApiStatus.DONE -> "Mars API - JSON Response"
                MarsApiStatus.ERROR -> "Failed to load Mars data"
                null -> "Waiting..."
            }
        }

        // Observe JSON response
        viewModel.json.observe(viewLifecycleOwner) { json ->
            jsonText.text = json ?: "No JSON data available."
        }

        return layout
    }
}
