package com.company.mvc_architecture

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.company.mvc_architecture.controller.CounterController
import com.company.mvc_architecture.controller.CounterControllerImpl
import com.company.mvc_architecture.databinding.ActivityMainBinding
import com.company.mvc_architecture.model.CounterModelImp
import com.company.mvc_architecture.view.CounterView

class MainActivity : AppCompatActivity(), CounterView {
    private lateinit var binding: ActivityMainBinding

    private val model by lazy { CounterModelImp() }
    private val controller: CounterController by lazy { CounterControllerImpl(model, this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.increment.setOnClickListener {
            controller.onIncrementClick()
        }

        binding.decrement.setOnClickListener {
            controller.onDecrementClick()
        }

    }

    override fun showText(counter: Int) {
        binding.countText.text = counter.toString()
    }
}