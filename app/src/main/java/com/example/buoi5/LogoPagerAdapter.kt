package com.example.buoi5

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class LogoPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    // Use drawable images provided by the user
    private val imageResIds = listOf(
        R.drawable.car1,
        R.drawable.car2,
        R.drawable.car3
    )

    override fun getItemCount(): Int = imageResIds.size

    override fun createFragment(position: Int): Fragment = LogoFragment.newInstance(imageResIds[position])
}


