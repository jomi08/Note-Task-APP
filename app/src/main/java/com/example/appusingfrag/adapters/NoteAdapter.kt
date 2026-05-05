package com.example.appusingfrag.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.appusingfrag.data.Note
import com.example.appusingfrag.R

class NoteAdapter(
    private val onPin: (Note) -> Unit,
    private val onDelete: (Note) -> Unit
) : RecyclerView.Adapter<NoteAdapter.VH>() {

    private var list = listOf<Note>()
    private var lastPosition = -1

    fun submitList(notes: List<Note>) {
        list = notes
        notifyDataSetChanged()
    }

    fun getItem(pos: Int) = list[pos]

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_note, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val note = list[position]

        holder.tvTitle.text = note.title
        holder.tvContent.text = note.content
        holder.tvMood.text = note.mood
        holder.tvTimestamp.text = android.text.format.DateFormat.format(
            "MMM dd, hh:mm a", note.timestamp
        )
        holder.cardNote.setCardBackgroundColor(Color.parseColor(note.colorHex))
        holder.ivPin.setImageResource(
            if (note.pinned) R.drawable.ic_pin_filled else R.drawable.ic_pin_outline
        )
        holder.ivPin.setOnClickListener {
            it.animate().scaleX(1.4f).scaleY(1.4f).setDuration(100)
                .withEndAction { it.animate().scaleX(1f).scaleY(1f).start() }.start()
            onPin(note)
        }

        setEntryAnimation(holder.itemView, position)
    }

    private fun setEntryAnimation(view: View, position: Int) {
        if (position > lastPosition) {
            val anim = AnimationUtils.loadAnimation(view.context, R.anim.slide_up_fade)
            view.startAnimation(anim)
            lastPosition = position
        }
    }

    override fun getItemCount() = list.size

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView     = view.findViewById(R.id.tvTitle)
        val tvContent: TextView   = view.findViewById(R.id.tvContent)
        val tvMood: TextView      = view.findViewById(R.id.tvMood)
        val tvTimestamp: TextView = view.findViewById(R.id.tvTimestamp)
        val cardNote: CardView    = view.findViewById(R.id.cardNote)  // fixed id
        val ivPin: ImageView      = view.findViewById(R.id.ivPin)
    }
}