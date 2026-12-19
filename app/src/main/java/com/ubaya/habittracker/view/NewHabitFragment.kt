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
import com.ubaya.habittracker.databinding.FragmentNewHabitBinding
import com.ubaya.habittracker.model.Habit
import com.ubaya.habittracker.viewmodel.NewHabitViewModel

class NewHabitFragment : Fragment() {
    private lateinit var binding: FragmentNewHabitBinding
    private lateinit var viewModel: NewHabitViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        binding = FragmentNewHabitBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[NewHabitViewModel::class.java]

        val adapter = ArrayAdapter(
            requireContext(), android.R.layout.simple_dropdown_item_1line, HabitIcons.names
        )
        binding.dropIcon.setAdapter(adapter)
        if (binding.dropIcon.text.isNullOrEmpty()) {
            binding.dropIcon.setText(HabitIcons.names[0], false)
        }

        binding.btnCreate.setOnClickListener { submit() }
        observeViewModel()
    }

    private fun submit() {
        val name = binding.editName.text.toString().trim()
        val desc = binding.editDescription.text.toString().trim()
        val goal = binding.editGoal.text.toString().trim().toIntOrNull()
        val unit = binding.editUnit.text.toString().trim()
        val icon = binding.dropIcon.text.toString()

        var valid = true
        binding.tilName.error = if (name.isEmpty()) { valid = false; "Habit name is required" } else null
        binding.tilDescription.error = if (desc.isEmpty()) { valid = false; "Description is required" } else null
        binding.tilGoal.error = if (goal == null || goal <= 0) { valid = false; "Goal must be a number > 0" } else null
        binding.tilUnit.error = if (unit.isEmpty()) { valid = false; "Unit is required" } else null
        binding.tilIcon.error = if (icon !in HabitIcons.names) { valid = false; "Select an icon" } else null

        if (!valid) return

        viewModel.addHabit(Habit(name, desc, goal!!, unit, icon, 0))
    }

    private fun observeViewModel() {
        viewModel.savedLD.observe(viewLifecycleOwner, Observer { saved ->
            if (saved) {
                Toast.makeText(requireContext(), "Habit created", Toast.LENGTH_SHORT).show()
                findNavController().popBackStack()   // kembali ke dashboard
            }
        })
    }
}
