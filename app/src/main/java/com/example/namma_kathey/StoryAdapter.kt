package com.example.namma_kathey

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.ImageButton
import android.widget.Button
import androidx.recyclerview.widget.RecyclerView
import android.content.Context

class StoryAdapter(
    var heroes: List<Hero>,
    var isEnglish: Boolean,
    private val listener: StoryInteractionListener
) : RecyclerView.Adapter<StoryAdapter.StoryViewHolder>() {

    interface StoryInteractionListener {
        fun onTTSClick(hero: Hero)
        fun onMapClick(hero: Hero)
        fun onQuizClick(hero: Hero)
    }

    class StoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val heroImage: ImageView? = view.findViewById(R.id.heroImage)
        val heroName: TextView? = view.findViewById(R.id.heroName)
        val heroStory: TextView? = view.findViewById(R.id.heroStory)
        val btnTTS: ImageButton? = view.findViewById(R.id.btnTTS)
        val btnMap: ImageButton? = view.findViewById(R.id.btnMap)
        val btnQuiz: Button? = view.findViewById(R.id.btnQuiz)
        val imgBadge: ImageView? = view.findViewById(R.id.imgBadge)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_story, parent, false)
        return StoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        val hero = heroes[position]
        val context = holder.itemView.context

        holder.heroName?.text = if (isEnglish) hero.name_en else hero.name_kn
        holder.heroStory?.text = if (isEnglish) hero.story_en else hero.story_kn

        val imageResId = context.resources.getIdentifier(hero.image_name, "drawable", context.packageName)
        if (imageResId != 0) {
            holder.heroImage?.setImageResource(imageResId)
        } else {
            holder.heroImage?.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        // Check for badge
        val sharedPref = context.getSharedPreferences("HERO_BADGES", Context.MODE_PRIVATE)
        val hasBadge = sharedPref.getBoolean("badge_${hero.id}", false)
        holder.imgBadge?.visibility = if (hasBadge) View.VISIBLE else View.GONE

        holder.btnTTS?.setOnClickListener { listener.onTTSClick(hero) }
        holder.btnMap?.setOnClickListener { listener.onMapClick(hero) }
        holder.btnQuiz?.setOnClickListener { listener.onQuizClick(hero) }
    }

    override fun getItemCount(): Int = heroes.size
}
