package com.example.comunicacionfragments

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), ColorChangeListener {

    private lateinit var bottomFragment: BottomFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val topFragment = TopFragment()
        bottomFragment = BottomFragment()

        supportFragmentManager.beginTransaction()
            .replace(R.id.topContainer, topFragment)
            .replace(R.id.bottomContainer, bottomFragment)
            .commit()
    }

    override fun changeColor(color: Int) {
        bottomFragment.setColor(color)
    }
}
