package com.example.buoi5

import android.app.Activity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class CustomSpinnerAdapter(
    private val context: Activity,
    private val list: ArrayList<CustomSpinnerModel>
) : ArrayAdapter<CustomSpinnerModel>(context, 0, list) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createItemView(position, convertView, parent)
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createItemView(position, convertView, parent)
    }

    private fun createItemView(position: Int, recycledView: View?, parent: ViewGroup): View {
        val view = recycledView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_brand, parent, false)

        val holderImage = view.findViewById<ImageView>(R.id.imageViewLogo)
        val holderName = view.findViewById<TextView>(R.id.txtTenHangXe)

        val item = list[position]
        holderImage.setImageResource(item.image)
        holderName.text = item.name

        return view
    }
}


