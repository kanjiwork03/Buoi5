package com.example.buoi5

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SpinnerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_spinner)

        val spinner = findViewById<Spinner>(R.id.spnrMenuCustom)

        val brands = arrayListOf(
            CustomSpinnerModel(R.drawable.ic_car, "BMW"),
            CustomSpinnerModel(R.drawable.ic_car, "Mercedes"),
            CustomSpinnerModel(R.drawable.ic_car, "Toyota"),
            CustomSpinnerModel(R.drawable.ic_car, "Ferrari"),
            CustomSpinnerModel(R.drawable.ic_car, "Honda"),
            CustomSpinnerModel(R.drawable.ic_car, "Chevy"),
            CustomSpinnerModel(R.drawable.ic_car, "Porsche"),
            CustomSpinnerModel(R.drawable.ic_car, "Cadillac")
        )

        spinner.adapter = CustomSpinnerAdapter(this, brands)

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val name = brands[position].name
                Toast.makeText(this@SpinnerActivity, "Vừa chọn $name", Toast.LENGTH_SHORT).show()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // no-op
            }
        }
    }
}


