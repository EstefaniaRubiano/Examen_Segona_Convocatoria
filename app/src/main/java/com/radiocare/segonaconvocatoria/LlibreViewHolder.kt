package com.radiocare.segonaconvocatoria

import android.graphics.Color
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.core.graphics.toColorInt

// Holder per a Llibre
class LlibreViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    private val tvTitol: TextView = itemView.findViewById(R.id.tvTitol)
    private val tvAutor: TextView = itemView.findViewById(R.id.tvAutor)
    private val tvGenere: TextView = itemView.findViewById(R.id.tvGenere)
    private val tvAny: TextView = itemView.findViewById(R.id.tvAny)
    private val tvEstat: TextView = itemView.findViewById(R.id.tvEstat)

    fun renderitza(llibre: Llibre) {
        tvTitol.text = llibre.titol
        tvAutor.text = llibre.autor
        tvGenere.text = llibre.genere.nom
        tvAny.inputType = llibre.any
        tvEstat.text = llibre.estat.nom

        val color = when (llibre.estat) {
            is Estat.PerLlegir -> "#FF9800".toColorInt()
            is Estat.Llegint   -> "#2196F3".toColorInt()
            is Estat.Llegit    -> "#4CAF50".toColorInt()
        }
        tvEstat.setTextColor(color)
    }

}