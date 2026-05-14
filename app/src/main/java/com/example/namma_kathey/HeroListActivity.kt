package com.example.namma_kathey

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HeroListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hero_list)

        val district = intent.getStringExtra("DISTRICT") ?: "Heroes"
        findViewById<TextView>(R.id.tvHeroListTitle).text = district

        val heroListObj = intent.getSerializableExtra("HEROES_LIST") as? HeroList
        val heroes = heroListObj?.heroes ?: emptyList()

        val rvHeroes = findViewById<RecyclerView>(R.id.rvHeroes)
        rvHeroes.layoutManager = LinearLayoutManager(this)
        rvHeroes.adapter = HeroAdapter(heroes, true) { selectedHero ->
            val intent = Intent(this, MainActivity::class.java)
            // Pass index or hero list to MainActivity
            intent.putExtra("SELECTED_HERO_ID", selectedHero.id)
            intent.putExtra("DISTRICT_HEROES", heroListObj)
            startActivity(intent)
        }
    }
}
