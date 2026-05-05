package com.example.appusingfrag.fragments

import android.os.Bundle
import android.view.*
import android.view.animation.AnimationUtils
import android.widget.ProgressBar
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels

import com.example.appusingfrag.viewmodel.NoteViewModel
import com.example.appusingfrag.viewmodel.TaskViewModel
import com.example.appusingfrag.R
import java.util.*

class HomeFragment : Fragment() {

    private val noteVM: NoteViewModel by activityViewModels()
    private val taskVM: TaskViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val tvGreeting = view.findViewById<TextView>(R.id.tvGreeting)
        val tvNoteCount = view.findViewById<TextView>(R.id.tvNoteCount)
        val tvTaskCount = view.findViewById<TextView>(R.id.tvTaskCount)
        val progressTasks = view.findViewById<ProgressBar>(R.id.progressTasks)
        val cardNotes = view.findViewById<CardView>(R.id.cardNotes)
        val cardTasks = view.findViewById<CardView>(R.id.cardTasks)

        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        tvGreeting.text = when {
            hour < 12 -> "Good Morning ☀️"
            hour < 16 -> "Good Afternoon 🌤"
            else      -> "Good Evening 🌙"
        }

        noteVM.noteCount.observe(viewLifecycleOwner) {
            tvNoteCount.text = "$it Notes"
        }

        taskVM.totalCount.observe(viewLifecycleOwner) { total ->
            taskVM.doneCount.observe(viewLifecycleOwner) { done ->
                tvTaskCount.text = "$done / $total Tasks Done"
                val progress = if (total == 0) 0 else (done * 100) / total
                progressTasks.setProgress(progress, true)
            }
        }

        listOf(cardNotes, cardTasks).forEachIndexed { i, card ->
            card.postDelayed({
                card.startAnimation(
                    AnimationUtils.loadAnimation(requireContext(), R.anim.slide_up_fade)
                )
            }, i * 120L)
        }

        cardNotes.setOnClickListener {
            it.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80)
                .withEndAction { it.animate().scaleX(1f).scaleY(1f).start() }.start()
            requireActivity().supportFragmentManager.beginTransaction()
                .setCustomAnimations(R.anim.slide_up_fade, R.anim.fade_out)
                .replace(R.id.fragment_container, NotesFragment())
                .commit()
        }
    }
}