package com.ubaya.habittracker.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.Navigation
import androidx.recyclerview.widget.RecyclerView
import com.ubaya.habittracker.R
import com.ubaya.habittracker.databinding.ItemHabitBinding
import com.ubaya.habittracker.model.Habit

class HabitListAdapter(
    private val habitList: ArrayList<Habit>,
    private val onPlus: (Habit) -> Unit,
    private val onMinus: (Habit) -> Unit
) : RecyclerView.Adapter<HabitListAdapter.HabitViewHolder>(), HabitCardListener {

    class HabitViewHolder(var binding: ItemHabitBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val binding = ItemHabitBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HabitViewHolder(binding)
    }

    override fun getItemCount(): Int = habitList.size

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {

        holder.binding.habit = habitList[position]
        holder.binding.listener = this
        holder.binding.executePendingBindings()
    }

    fun updateHabitList(newList: List<Habit>) {
        habitList.clear()
        habitList.addAll(newList)
        notifyDataSetChanged()
    }

    override fun onPlusClick(v: View, habit: Habit) {
        onPlus(habit)
    }

    override fun onMinusClick(v: View, habit: Habit) {
        onMinus(habit)
    }

    override fun onTitleClick(v: View, habit: Habit) {
        val bundle = Bundle()
        bundle.putInt("uuid", habit.uuid)
        Navigation.findNavController(v).navigate(R.id.actionEditHabitFragment, bundle)
    }
}
