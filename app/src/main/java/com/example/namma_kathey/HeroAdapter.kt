package com.example.namma_kathey

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HeroAdapter(
    private val heroes: List<Hero>,
    private val isEnglish: Boolean,
    private val onClick: (Hero) -> Unit
) : RecyclerView.Adapter<HeroAdapter.HeroViewHolder>() {

    class HeroViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivThumb: ImageView = view.findViewById(R.id.ivHeroThumb)
        val tvName: TextView = view.findViewById(R.id.tvHeroName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HeroViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_hero, parent, false)
        return HeroViewHolder(view)
    }

    override fun onBindViewHolder(holder: HeroViewHolder, position: Int) {
        val hero = heroes[position]
        holder.tvName.text = if (isEnglish) hero.name_en else hero.name_kn
        
        val context = holder.itemView.context
        val resId = context.resources.getIdentifier(hero.image_name, "drawable", context.packageName)
        if (resId != 0) {
            holder.ivThumb.setImageResource(resId)
        } else {
            holder.ivThumb.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        holder.itemView.setOnClickListener { onClick(hero) }
    }

    override fun getItemCount() = heroes.size
}
