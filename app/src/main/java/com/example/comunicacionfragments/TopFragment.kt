package com.example.comunicacionfragments

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button

class TopFragment : Fragment() {

    private var listener: ColorChangeListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is ColorChangeListener) {
            listener = context
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_top, container, false)

        val btnRed = view.findViewById<Button>(R.id.btnRed)
        val btnBlue = view.findViewById<Button>(R.id.btnBlue)

        btnRed.setOnClickListener {
            listener?.changeColor(Color.RED)
        }

        btnBlue.setOnClickListener {
            listener?.changeColor(Color.BLUE)
        }

        return view
    }
}
