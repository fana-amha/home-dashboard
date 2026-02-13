package com.example.homedashboard

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class Home : AppCompatActivity() {

    private lateinit var addCard: CardView
    private lateinit var bankCard: CardView
    private lateinit var ideasCard: CardView
    private lateinit var linkCard: CardView
    private lateinit var wifiCard: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home) // XML layout

        // Find the CardView from XML
        bankCard = findViewById(R.id.bank_card)
        addCard = findViewById(R.id.add_card)
        ideasCard = findViewById(R.id.ideas_card)
        linkCard = findViewById(R.id.links_card)
        wifiCard = findViewById(R.id.wifi_card)


        // Set click listener to open AddActivity
        addCard.setOnClickListener {
            val intent = Intent(this, AddActivity::class.java)
            startActivity(intent)
        }
        bankCard.setOnClickListener {
            val intent = Intent(this, BacklogActivity::class.java)
            startActivity(intent)
        }
        ideasCard.setOnClickListener {
            val intent = Intent(this, IdeasActivity::class.java)
            startActivity(intent)
        }
        linkCard.setOnClickListener {
            val intent = Intent(this, LinkActivity::class.java)
            startActivity(intent)
        }
        wifiCard.setOnClickListener {
            val intent = Intent(this, WifiActivity::class.java)
            startActivity(intent)
        }

    }
}
