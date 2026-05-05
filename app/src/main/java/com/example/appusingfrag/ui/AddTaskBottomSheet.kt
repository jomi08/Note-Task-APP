package com.example.appusingfrag.ui

import android.os.Bundle
import android.view.*
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.activityViewModels

import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.example.appusingfrag.data.Task
import com.example.appusingfrag.viewmodel.TaskViewModel
import com.example.appusingfrag.R

class AddTaskBottomSheet : BottomSheetDialogFragment() {

    private val viewModel: TaskViewModel by activityViewModels()
    private var selectedPriority = "🟡 Medium"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.bottom_sheet_task, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etTaskTitle = view.findViewById<EditText>(R.id.etTaskTitle)
        val btnLow = view.findViewById<Button>(R.id.btnLow)
        val btnMedium = view.findViewById<Button>(R.id.btnMedium)
        val btnHigh = view.findViewById<Button>(R.id.btnHigh)
        val btnSaveTask = view.findViewById<Button>(R.id.btnSaveTask)

        listOf(btnLow, btnMedium, btnHigh).forEach { btn ->
            btn.setOnClickListener {
                selectedPriority = btn.text.toString()
                listOf(btnLow, btnMedium, btnHigh).forEach { b ->
                    b.alpha = if (b == btn) 1f else 0.4f
                }
                btn.animate().scaleX(1.15f).scaleY(1.15f).setDuration(100)
                    .withEndAction { btn.animate().scaleX(1f).scaleY(1f).start() }.start()
            }
        }

        btnSaveTask.setOnClickListener {
            val title = etTaskTitle.text.toString().trim()
            if (title.isEmpty()) {
                etTaskTitle.error = "What's the task?"
                return@setOnClickListener
            }
            viewModel.insert(Task(title = title, priority = selectedPriority))
            Toast.makeText(context, "Task added! ✅", Toast.LENGTH_SHORT).show()
            dismiss()
        }
    }
}