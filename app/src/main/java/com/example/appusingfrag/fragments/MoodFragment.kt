package com.example.appusingfrag.fragments


import android.os.Bundle
import android.view.*
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

import com.example.appusingfrag.adapters.NoteAdapter
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.example.appusingfrag.viewmodel.NoteViewModel
import com.example.appusingfrag.R

class MoodFragment : Fragment() {

    private val viewModel: NoteViewModel by activityViewModels()
    private lateinit var adapter: NoteAdapter

    private val moods = listOf("😊 Happy", "😤 Focused", "😴 Chill", "🔥 Hyped", "💭 Reflective")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_mood, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val recyclerMoodNotes = view.findViewById<RecyclerView>(R.id.recyclerMoodNotes)
        val chipGroupMoods = view.findViewById<ChipGroup>(R.id.chipGroupMoods)
        val tvMoodEmpty = view.findViewById<TextView>(R.id.tvMoodEmpty)

        adapter = NoteAdapter(
            onPin = { note -> viewModel.togglePin(note.id, !note.pinned) },
            onDelete = { note -> viewModel.delete(note) }
        )
        recyclerMoodNotes.layoutManager = LinearLayoutManager(requireContext())
        recyclerMoodNotes.adapter = adapter

        moods.forEach { mood ->
            val chip = Chip(requireContext()).apply {
                text = mood
                isCheckable = true
                setOnCheckedChangeListener { _, checked ->
                    if (checked) {
                        animate().scaleX(1.1f).scaleY(1.1f).setDuration(120)
                            .withEndAction { animate().scaleX(1f).scaleY(1f).start() }.start()
                        viewModel.getByMood(mood).observe(viewLifecycleOwner) { notes ->
                            adapter.submitList(notes)
                            tvMoodEmpty.visibility =
                                if (notes.isEmpty()) View.VISIBLE else View.GONE
                        }
                    }
                }
            }
            chipGroupMoods.addView(chip)
        }

        viewModel.allNotes.observe(viewLifecycleOwner) { adapter.submitList(it) }
    }
}