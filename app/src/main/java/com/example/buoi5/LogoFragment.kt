package com.example.buoi5

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.fragment.app.Fragment
import coil.load

class LogoFragment : Fragment(R.layout.fragment_logo) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val imageView: ImageView = view.findViewById(R.id.imgLogo)
        val resId = arguments?.getInt(ARG_RES_ID, 0) ?: 0
        if (resId != 0) {
            imageView.setImageResource(resId)
        } else {
            val url = requireArguments().getString(ARG_URL).orEmpty()
            imageView.load(url)
        }
    }

    companion object {
        private const val ARG_URL = "image_url"
        private const val ARG_RES_ID = "res_id"

        fun newInstance(imageUrl: String): LogoFragment {
            val fragment = LogoFragment()
            fragment.arguments = Bundle().apply { putString(ARG_URL, imageUrl) }
            return fragment
        }

        fun newInstance(resId: Int): LogoFragment {
            val fragment = LogoFragment()
            fragment.arguments = Bundle().apply { putInt(ARG_RES_ID, resId) }
            return fragment
        }
    }
}


