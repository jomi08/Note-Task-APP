package com.example.appusingfrag.adapters

import android.graphics.Paint
import android.view.*
import android.view.animation.AnimationUtils
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

import com.example.appusingfrag.data.Task
import com.example.appusingfrag.R

class TaskAdapter(
    private val onToggle: (Task) -> Unit,
    private val onDelete: (Task) -> Unit
) : RecyclerView.Adapter<TaskAdapter.VH>() {

    private var list = listOf<Task>()
    private var lastPosition = -1

    fun submitList(tasks: List<Task>) {
        list = tasks
        notifyDataSetChanged()
    }

    fun getItem(pos: Int) = list[pos]

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val task = list[position]

        holder.tvTaskTitle.text = task.title
        holder.tvPriority.text = task.priority
        holder.checkbox.isChecked = task.done

        holder.tvTaskTitle.paintFlags = if (task.done)
            holder.tvTaskTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        else
            holder.tvTaskTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()

        holder.checkbox.setOnClickListener {
            holder.checkbox.animate().scaleX(1.3f).scaleY(1.3f).setDuration(100)
                .withEndAction {
                    holder.checkbox.animate().scaleX(1f).scaleY(1f).start()
                }.start()
            onToggle(task)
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
        val tvTaskTitle: TextView = view.findViewById(R.id.tvTaskTitle)
        val tvPriority: TextView = view.findViewById(R.id.tvPriority)
        val checkbox: CheckBox = view.findViewById(R.id.checkbox)
    }
}