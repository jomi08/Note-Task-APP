package com.example.appusingfrag

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.appusingfrag.fragments.HomeFragment
import com.example.appusingfrag.fragments.MoodFragment
import com.example.appusingfrag.fragments.NotesFragment
import com.example.appusingfrag.fragments.TasksFragment
import com.example.appusingfrag.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R
            .layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        loadFragment(HomeFragment())

        bottomNav.setOnItemSelectedListener { item ->
            val fragment = when (item.itemId) {
                R.id.nav_home  -> HomeFragment()
                R.id.nav_notes -> NotesFragment()
                R.id.nav_tasks -> TasksFragment()
                else           -> MoodFragment()
            }
            supportFragmentManager.beginTransaction()
                .setCustomAnimations(R.anim.slide_up_fade, R.anim.fade_out)
                .replace(R.id.fragment_container, fragment)
                .commit()
            true
        }
    }

    private fun loadFragment(f: androidx.fragment.app.Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, f)
            .commit()
    }
}