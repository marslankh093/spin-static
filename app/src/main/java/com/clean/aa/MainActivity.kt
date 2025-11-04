package com.clean.aa

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.clean.aa.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: BloodBankAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sampleData = listOf(
            BloodBankItem(
                "Red Cross Blood Center",
                "03001234567",
                "https://redcross.org",
                "123 Main Street, Lahore"
            ),
            BloodBankItem(
                "LifeSave Blood Bank",
                "03119876543",
                "https://lifesave.org",
                "Model Town, Karachi"
            ),
            BloodBankItem(
                "Hope Blood Services",
                "03211223344",
                "https://hopeblood.pk",
                "Jinnah Avenue, Islamabad"
            )
        )

        adapter = BloodBankAdapter(sampleData)
    }
}
