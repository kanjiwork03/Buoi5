package com.example.buoi5

import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class FragmentHostActivity : AppCompatActivity() {
    private lateinit var spinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fragment)

        spinner = findViewById(R.id.spinnerFragments)

        val items = listOf("Fragment 1", "Fragment 2")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        initDefaultFragment()
        addEvents()
    }

    private fun initDefaultFragment() {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.frame_container, FragmentOne())
            commit()
        }
    }

    private fun addEvents() {
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: android.view.View?,
                position: Int,
                id: Long
            ) {
                when (position) {
                    0 -> supportFragmentManager.beginTransaction().apply {
                        replace(R.id.frame_container, FragmentOne())
                        commit()
                    }
                    else -> supportFragmentManager.beginTransaction().apply {
                        replace(R.id.frame_container, FragmentTwo())
                        commit()
                    }
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // no-op
            }
        }
    }
}


