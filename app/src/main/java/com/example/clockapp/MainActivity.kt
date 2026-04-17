package com.example.clockapp

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.clockapp.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val handler = Handler(Looper.getMainLooper())

    private val timeFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
    private val dateFormat = SimpleDateFormat("yyyy年MM月dd日 (EEE)", Locale.JAPANESE)

    private val updateClock = object : Runnable {
        override fun run() {
            val now = Date()
            binding.textTime.text = timeFormat.format(now)
            binding.textDate.text = dateFormat.format(now)
            handler.postDelayed(this, 1000)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    override fun onResume() {
        super.onResume()
        handler.post(updateClock)
    }

    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(updateClock)
    }
}
