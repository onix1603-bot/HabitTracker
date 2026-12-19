package com.ubaya.habittracker.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.ubaya.habittracker.R
import com.ubaya.habittracker.databinding.ItemHabitBinding
import com.ubaya.habittracker.model.Habit

class HabitListAdapter(
    private val habitList: ArrayList<Habit>,
    private val onPlus: (Habit) -> Unit,
    private val onMinus: (Habit) -> Unit
) : RecyclerView.Adapter<HabitListAdapter.HabitViewHolder>() {

    class HabitViewHolder(var binding: ItemHabitBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val binding = ItemHabitBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HabitViewHolder(binding)
    }

    override fun getItemCount(): Int = habitList.size

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        val habit = habitList[position]
        val done = habit.isCompleted()
        val ctx = holder.binding.root.context
        val green = ContextCompat.getColor(ctx, R.color.habit_green)

        with(holder.binding) {
            imgIcon.setImageResource(HabitIcons.getResId(habit.iconName))
            txtName.text = habit.name
            txtDesc.text = habit.description
            txtProgress.text = "${habit.progress} / ${habit.goal} ${habit.unit}"

            progressBar.max = habit.goal
            progressBar.progress = habit.progress

            imgDone.visibility = if (done) View.VISIBLE else View.GONE

            if (done) {
                txtStatus.text = "Completed"
                txtStatus.setBackgroundResource(R.drawable.bg_status_completed)
                txtStatus.setTextColor(ContextCompat.getColor(ctx, android.R.color.white))
                progressBar.setIndicatorColor(green)
                cardHabit.strokeWidth = (3 * ctx.resources.displayMetrics.density).toInt()
            } else {
                txtStatus.text = "In Progress"
                txtStatus.setBackgroundResource(R.drawable.bg_status_progress)
                txtStatus.setTextColor(ContextCompat.getColor(ctx, R.color.habit_text_grey))
                progressBar.setIndicatorColor(ContextCompat.getColor(ctx, R.color.habit_purple))
                cardHabit.strokeWidth = 0
            }


            btnPlus.isEnabled = !done
            btnMinus.isEnabled = !done && habit.progress > 0

            btnPlus.setOnClickListener { onPlus(habit) }
            btnMinus.setOnClickListener { onMinus(habit) }
        }
    }

    fun updateHabitList(newList: ArrayList<Habit>) {
        habitList.clear()
        habitList.addAll(newList)
        notifyDataSetChanged()
    }
}
