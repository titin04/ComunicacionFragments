package com.example.comunicacionfragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

class BottomFragment : Fragment() {

    private lateinit var layout: View

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        layout = inflater.inflate(R.layout.fragment_bottom, container, false)
        return layout
    }

    fun setColor(color: Int) {
        layout.setBackgroundColor(color)
    }
}
