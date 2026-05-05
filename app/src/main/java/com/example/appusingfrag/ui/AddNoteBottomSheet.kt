package com.example.appusingfrag.ui

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.*
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.activityViewModels

import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.example.appusingfrag.data.Note
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.example.appusingfrag.viewmodel.NoteViewModel
import com.example.appusingfrag.R

class AddNoteBottomSheet : BottomSheetDialogFragment() {

    private val viewModel: NoteViewModel by activityViewModels()

    private val moods = listOf("😊 Happy", "😤 Focused", "😴 Chill", "🔥 Hyped", "💭 Reflective")
    private val colors = listOf("#FF6B6B", "#FFD93D", "#6BCB77", "#4D96FF", "#C77DFF", "#FF6FC8")
    private var selectedMood = moods[0]
    private var selectedColor = colors[0]

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.bottom_sheet_note, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etNoteTitle = view.findViewById<EditText>(R.id.etNoteTitle)
        val etNoteContent = view.findViewById<EditText>(R.id.etNoteContent)
        val chipGroupMood = view.findViewById<ChipGroup>(R.id.chipGroupMood)
        val colorPickerRow = view.findViewById<LinearLayout>(R.id.colorPickerRow)
        val btnSaveNote = view.findViewById<Button>(R.id.btnSaveNote)

        setupMoodChips(chipGroupMood)
        setupColorPicker(colorPickerRow)

        btnSaveNote.setOnClickListener {
            val title = etNoteTitle.text.toString().trim()
            val content = etNoteContent.text.toString().trim()
            if (title.isEmpty()) {
                etNoteTitle.error = "Give your note a title!"
                return@setOnClickListener
            }
            viewModel.insert(
                Note(
                    title = title, content = content,
                    mood = selectedMood, colorHex = selectedColor
                )
            )
            it.animate().scaleX(0.9f).scaleY(0.9f).setDuration(80)
                .withEndAction { it.animate().scaleX(1f).scaleY(1f).start() }.start()
            Toast.makeText(context, "Note saved! 📝", Toast.LENGTH_SHORT).show()
            dismiss()
        }
    }

    private fun setupMoodChips(chipGroup: ChipGroup) {
        moods.forEach { mood ->
            val chip = Chip(requireContext()).apply {
                text = mood
                isCheckable = true
                setOnCheckedChangeListener { _, checked -> if (checked) selectedMood = mood }
            }
            chipGroup.addView(chip)
        }
        (chipGroup.getChildAt(0) as? Chip)?.isChecked = true
    }

    private fun setupColorPicker(colorPickerRow: LinearLayout) {
        colors.forEach { hex ->
            val dot = View(requireContext()).apply {
                layoutParams = ViewGroup.MarginLayoutParams(80, 80).apply { setMargins(8, 0, 8, 0) }
                setBackgroundResource(R.drawable.bg_color_circle)
                backgroundTintList = ColorStateList.valueOf(Color.parseColor(hex))
                setOnClickListener {
                    selectedColor = hex
                    animate().scaleX(1.3f).scaleY(1.3f).setDuration(100)
                        .withEndAction { animate().scaleX(1f).scaleY(1f).start() }.start()
                }
            }
            colorPickerRow.addView(dot)
        }
    }
}