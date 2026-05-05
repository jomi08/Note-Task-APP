package com.example.appusingfrag.fragments


import android.graphics.Canvas
import android.graphics.Color
import android.os.Bundle
import android.view.*
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.appusingfrag.adapters.NoteAdapter

import com.google.android.material.floatingactionbutton.FloatingActionButton
import it.xabaras.android.recyclerview.swipedecorator.RecyclerViewSwipeDecorator
import com.example.appusingfrag.ui.AddNoteBottomSheet
import com.example.appusingfrag.viewmodel.NoteViewModel
import com.example.appusingfrag.R


class NotesFragment : Fragment() {

    private val viewModel: NoteViewModel by activityViewModels()
    private lateinit var adapter: NoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_notes, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val recyclerNotes = view.findViewById<RecyclerView>(R.id.recyclerNotes)
        val tvEmpty = view.findViewById<TextView>(R.id.tvEmpty)
        val fabAddNote = view.findViewById<FloatingActionButton>(R.id.fabAddNote)

        adapter = NoteAdapter(
            onPin = { note -> viewModel.togglePin(note.id, !note.pinned) },
            onDelete = { note -> viewModel.delete(note) }
        )

        recyclerNotes.layoutManager =
            StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        recyclerNotes.adapter = adapter

        ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            override fun onMove(
                rv: RecyclerView,
                vh: RecyclerView.ViewHolder,
                t: RecyclerView.ViewHolder
            ) = false

            override fun onSwiped(vh: RecyclerView.ViewHolder, dir: Int) {
                viewModel.delete(adapter.getItem(vh.adapterPosition))
            }

            override fun onChildDraw(
                c: Canvas, rv: RecyclerView,
                vh: RecyclerView.ViewHolder, dX: Float, dY: Float,
                actionState: Int, active: Boolean
            ) {
                RecyclerViewSwipeDecorator.Builder(c, rv, vh, dX, dY, actionState, active)
                    .addBackgroundColor(Color.parseColor("#EF5350"))
                    .addActionIcon(android.R.drawable.ic_menu_delete)
                    .create().decorate()
                super.onChildDraw(c, rv, vh, dX, dY, actionState, active)
            }
        }).attachToRecyclerView(recyclerNotes)

        viewModel.allNotes.observe(viewLifecycleOwner) { notes ->
            adapter.submitList(notes)
            tvEmpty.visibility = if (notes.isEmpty()) View.VISIBLE else View.GONE
        }

        fabAddNote.setOnClickListener {
            it.animate().rotation(it.rotation + 360f).setDuration(400).start()
            AddNoteBottomSheet().show(parentFragmentManager, "add_note")
        }
    }
}