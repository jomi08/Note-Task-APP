package com.example.appusingfrag.fragments


import android.graphics.Canvas
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

import com.example.appusingfrag.adapters.TaskAdapter
import com.example.appusingfrag.ui.AddTaskBottomSheet
import com.example.appusingfrag.viewmodel.TaskViewModel
import com.example.appusingfrag.R
import com.google.android.material.floatingactionbutton.FloatingActionButton
import it.xabaras.android.recyclerview.swipedecorator.RecyclerViewSwipeDecorator

class TasksFragment : Fragment() {

    private val viewModel: TaskViewModel by activityViewModels()
    private lateinit var adapter: TaskAdapter

    private lateinit var recyclerTasks: RecyclerView
    private lateinit var tvEmpty: TextView
    private lateinit var tvProgress: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var fabAddTask: FloatingActionButton
    private lateinit var confettiView: View

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_tasks, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bindViews(view)
        setupAdapter()
        setupRecycler()
        setupSwipeToDelete()
        observeViewModel()
        setupFab()
    }

    private fun bindViews(view: View) {
        recyclerTasks = view.findViewById(R.id.recyclerTasks)
        tvEmpty       = view.findViewById(R.id.tvEmpty)
        tvProgress    = view.findViewById(R.id.tvProgress)
        progressBar   = view.findViewById(R.id.progressBar)
        fabAddTask    = view.findViewById(R.id.fabAddTask)
        confettiView  = view.findViewById(R.id.confettiView)
    }

    private fun setupAdapter() {
        adapter = TaskAdapter(
            onToggle = { task ->
                viewModel.toggleDone(task.id, !task.done)
                if (!task.done) {
                    val method = confettiView.javaClass.getMethod("burst")
                    method.invoke(confettiView)
                }
            },
            onDelete = { task -> viewModel.delete(task) }
        )
    }

    private fun setupRecycler() {
        recyclerTasks.layoutManager = LinearLayoutManager(requireContext())
        recyclerTasks.adapter = adapter
    }

    private fun setupSwipeToDelete() {
        val swipeCallback = object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {

            override fun onMove(
                rv: RecyclerView,
                vh: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ) = false

            override fun onSwiped(vh: RecyclerView.ViewHolder, direction: Int) {
                viewModel.delete(adapter.getItem(vh.adapterPosition))
            }

            override fun onChildDraw(
                c: Canvas,
                rv: RecyclerView,
                vh: RecyclerView.ViewHolder,
                dX: Float, dY: Float,
                actionState: Int,
                active: Boolean
            ) {
                RecyclerViewSwipeDecorator.Builder(c, rv, vh, dX, dY, actionState, active)
                    .addBackgroundColor(Color.parseColor("#EF5350"))
                    .addActionIcon(android.R.drawable.ic_menu_delete)
                    .create()
                    .decorate()
                super.onChildDraw(c, rv, vh, dX, dY, actionState, active)
            }
        }
        ItemTouchHelper(swipeCallback).attachToRecyclerView(recyclerTasks)
    }

    private fun observeViewModel() {
        viewModel.allTasks.observe(viewLifecycleOwner) { tasks ->
            adapter.submitList(tasks)
            tvEmpty.visibility = if (tasks.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.doneCount.observe(viewLifecycleOwner) { done ->
            viewModel.totalCount.observe(viewLifecycleOwner) { total ->
                val progress = if (total == 0) 0 else (done * 100) / total
                progressBar.setProgress(progress, true)
                tvProgress.text = "$done of $total done"
            }
        }
    }

    private fun setupFab() {
        fabAddTask.setOnClickListener {
            it.animate().rotation(it.rotation + 360f).setDuration(400).start()
            AddTaskBottomSheet().show(parentFragmentManager, "add_task")
        }
    }
}