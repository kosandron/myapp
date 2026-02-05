package com.kosandron.football.presentation.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.kosandron.football.R
import com.kosandron.football.domain.models.Game

class NewsAdapter() :
    PagingDataAdapter<Game, GamesViewHolder>(GameDiffItemCallback) {

    override fun onBindViewHolder(holder: GamesViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GamesViewHolder {
        return GamesViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_game_preview, parent, false)
        )
    }
}

class GamesViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    fun bind(game: Game?) {
        val date: TextView = itemView.findViewById(R.id.dateTextView)
        val home: TextView = itemView.findViewById(R.id.homeTextView)
        val guest: TextView = itemView.findViewById(R.id.guestTextView)
        val liague: TextView = itemView.findViewById(R.id.placeTextView)

        date.text = game?.date.toString()
        home.text = game?.homeTeam?.name.toString()
        guest.text = game?.awayTeam?.name.toString()
        liague.text = game?.season?.league?.name.toString()
    }
}

private object GameDiffItemCallback : DiffUtil.ItemCallback<Game>() {
    override fun areItemsTheSame(oldItem: Game, newItem: Game): Boolean {
        return oldItem == newItem
    }

    override fun areContentsTheSame(oldItem: Game, newItem: Game): Boolean {
        return oldItem.id == newItem.id
    }

}