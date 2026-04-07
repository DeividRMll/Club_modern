package com.club.club_modern

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.club.club_modern.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Initial setup for the right fragment if empty
        if (savedInstanceState == null) {
            val defaultFragment = ContentFragment.newInstance("Apartasuite")
            supportFragmentManager.beginTransaction()
                .replace(R.id.content_fragment_container, defaultFragment)
                .commit()
        }
    }
    
    fun onCategorySelected(categoryId: String) {
        val newFragment = ContentFragment.newInstance(categoryId)
        supportFragmentManager.beginTransaction()
            .replace(R.id.content_fragment_container, newFragment)
            .commit()
    }
}