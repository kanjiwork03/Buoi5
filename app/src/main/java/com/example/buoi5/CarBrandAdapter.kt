package com.example.buoi5

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class CarBrandAdapter(
    context: Context,
    private val items: List<CarBrand>
) : ArrayAdapter<CarBrand>(context, 0, items) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createItemView(position, convertView, parent)
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createItemView(position, convertView, parent)
    }

    private fun createItemView(position: Int, recycledView: View?, parent: ViewGroup): View {
        val view = recycledView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_brand, parent, false)

        val logoView = view.findViewById<ImageView>(R.id.imageViewLogo)
        val nameView = view.findViewById<TextView>(R.id.txtTenHangXe)

        val item = items[position]
        logoView.setImageResource(item.logoRes)
        nameView.text = item.name

        return view
    }
}


