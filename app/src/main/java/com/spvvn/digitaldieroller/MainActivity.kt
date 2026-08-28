package com.spvvn.digitaldieroller

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.spvvn.digitaldieroller.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val dieRoller = DieRoller()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rollButton.setOnClickListener {
            showRoll(dieRoller.roll())
        }
    }

    private fun showRoll(value: Int) {
        binding.dieValue.text = value.toString()
        binding.resultLabel.text = getString(R.string.roll_result, value)
        binding.resultLabel.visibility = View.VISIBLE
    }
}
