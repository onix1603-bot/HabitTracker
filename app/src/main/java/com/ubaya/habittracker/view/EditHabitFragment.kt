package com.ubaya.habittracker.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.ubaya.habittracker.databinding.FragmentEditHabitBinding
import com.ubaya.habittracker.viewmodel.EditHabitViewModel

class EditHabitFragment : Fragment(), EditHabitListener {
    private lateinit var binding: FragmentEditHabitBinding
    private lateinit var viewModel: EditHabitViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        binding = FragmentEditHabitBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[EditHabitViewModel::class.java]


        val adapter = ArrayAdapter(
            requireContext(), android.R.layout.simple_dropdown_item_1line, HabitIcons.names
        )
        binding.dropIcon.setAdapter(adapter)


        val uuid = requireArguments().getInt("uuid")
        viewModel.fetch(uuid)


        binding.listener = this
        observeViewModel()
    }

    private fun observeViewModel() {
        viewModel.habitLD.observe(viewLifecycleOwner, Observer {
            // data habit dipasang ke variable "habit" di layout (two way binding)
            binding.habit = it
            binding.dropIcon.setText(it.iconName, false)
        })

        viewModel.savedLD.observe(viewLifecycleOwner, Observer { saved ->
            if (saved) {
                Toast.makeText(requireContext(), "Habit updated", Toast.LENGTH_SHORT).show()
                findNavController().popBackStack()
            }
        })
    }


    override fun onSubmitClick(v: View) {
        val habit = binding.habit ?: return


        val name = habit.name.trim()
        val desc = habit.description.trim()
        val unit = habit.unit.trim()

        val goal = binding.editGoal.text.toString().trim().toIntOrNull()
        val icon = binding.dropIcon.text.toString()

        var valid = true
        binding.tilName.error = if (name.isEmpty()) { valid = false; "Habit name is required" } else null
        binding.tilDescription.error = if (desc.isEmpty()) { valid = false; "Description is required" } else null
        binding.tilGoal.error = if (goal == null || goal <= 0) { valid = false; "Goal must be a number > 0" } else null
        binding.tilUnit.error = if (unit.isEmpty()) { valid = false; "Unit is required" } else null
        binding.tilIcon.error = if (icon !in HabitIcons.names) { valid = false; "Select an icon" } else null

        if (!valid) return

        habit.name = name
        habit.description = desc
        habit.unit = unit
        habit.goal = goal!!
        habit.iconName = icon
        if (habit.progress > habit.goal) habit.progress = habit.goal

        viewModel.update(habit)
    }
}
