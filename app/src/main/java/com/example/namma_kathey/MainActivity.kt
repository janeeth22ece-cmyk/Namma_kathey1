package com.example.namma_kathey

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import java.util.*

class MainActivity : AppCompatActivity(), StoryAdapter.StoryInteractionListener, TextToSpeech.OnInitListener {

    private var isEnglish = true
    private var tts: TextToSpeech? = null
    private lateinit var viewPager: ViewPager2
    private lateinit var adapter: StoryAdapter
    private val TAG = "MainActivityLog"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tts = TextToSpeech(this, this)

        val districtHeroesObj = intent.getSerializableExtra("DISTRICT_HEROES") as? HeroList
        val selectedHeroId = intent.getIntExtra("SELECTED_HERO_ID", -1)
        val heroes = districtHeroesObj?.heroes ?: emptyList()

        if (heroes.isEmpty()) {
            finish()
            return
        }

        viewPager = findViewById(R.id.storyViewPager)
        val btnToggle = findViewById<Button>(R.id.btnLanguageToggle)

        adapter = StoryAdapter(heroes, isEnglish, this)
        viewPager.adapter = adapter

        // Set starting position
        val startPos = heroes.indexOfFirst { it.id == selectedHeroId }
        if (startPos != -1) {
            viewPager.setCurrentItem(startPos, false)
        }

        btnToggle.setOnClickListener {
            isEnglish = !isEnglish
            adapter.isEnglish = isEnglish
            adapter.notifyDataSetChanged()
            stopTTS()
            Toast.makeText(this, if (isEnglish) "English" else "ಕನ್ನಡ", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(if (isEnglish) Locale.ENGLISH else Locale("kn", "IN"))
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e(TAG, "Language not supported")
            }
        }
    }

    override fun onTTSClick(hero: Hero) {
        val text = if (isEnglish) hero.story_en else hero.story_kn
        tts?.setLanguage(if (isEnglish) Locale.ENGLISH else Locale("kn", "IN"))
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    private fun stopTTS() {
        tts?.stop()
    }

    override fun onMapClick(hero: Hero) {
        val gmmIntentUri = Uri.parse("geo:${hero.latitude},${hero.longitude}?q=${Uri.encode(hero.name_en)}")
        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
        mapIntent.setPackage("com.google.android.apps.maps")
        if (mapIntent.resolveActivity(packageManager) != null) {
            startActivity(mapIntent)
        } else {
            Toast.makeText(this, "Google Maps not found", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onQuizClick(hero: Hero) {
        val intent = Intent(this, QuizActivity::class.java)
        intent.putExtra("HERO_ID", hero.id)
        intent.putExtra("QUIZ_DATA", ArrayList(hero.quiz))
        startActivity(intent)
    }

    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged() // Refresh badge visibility if earned
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
