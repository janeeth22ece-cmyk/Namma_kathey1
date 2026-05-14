package com.example.namma_kathey

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets

class DistrictListActivity : AppCompatActivity() {

    private lateinit var heroList: List<Hero>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_district_list)

        loadHeroes()

        val districts = heroList.map { it.district }.distinct().sorted()
        
        val rvDistricts = findViewById<RecyclerView>(R.id.rvDistricts)
        rvDistricts.layoutManager = LinearLayoutManager(this)
        rvDistricts.adapter = DistrictAdapter(districts) { selectedDistrict ->
            val intent = Intent(this, HeroListActivity::class.java)
            intent.putExtra("DISTRICT", selectedDistrict)
            // Filter heroes for the selected district and pass them
            val filteredHeroes = heroList.filter { it.district == selectedDistrict }
            intent.putExtra("HEROES_LIST", HeroList(filteredHeroes))
            startActivity(intent)
        }
    }

    private fun loadHeroes() {
        val jsonString = try {
            assets.open("stories.json").use { inputStream ->
                InputStreamReader(inputStream, StandardCharsets.UTF_8).use { it.readText() }
            }
        } catch (e: Exception) {
            Log.e("DistrictList", "Error reading JSON", e)
            ""
        }

        if (jsonString.isNotEmpty()) {
            heroList = try {
                Gson().fromJson(jsonString, HeroList::class.java).heroes
            } catch (e: Exception) {
                emptyList()
            }
        } else {
            heroList = emptyList()
        }
    }
}
