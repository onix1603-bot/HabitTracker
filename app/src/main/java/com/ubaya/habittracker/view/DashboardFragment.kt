package com.ubaya.habittracker.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.ubaya.habittracker.R
import com.ubaya.habittracker.databinding.FragmentDashboardBinding
import com.ubaya.habittracker.viewmodel.HabitListViewModel

class DashboardFragment : Fragment() {
    private lateinit var binding: FragmentDashboardBinding
    private lateinit var viewModel: HabitListViewModel
    private lateinit var habitAdapter: HabitListAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[HabitListViewModel::class.java]

        habitAdapter = HabitListAdapter(
            arrayListOf(),
            { habit -> viewModel.increase(habit) },
            { habit -> viewModel.decrease(habit) }
        )
        binding.recViewHabit.layoutManager = LinearLayoutManager(context)
        binding.recViewHabit.adapter = habitAdapter

        binding.fabAdd.setOnClickListener {
            findNavController().navigate(R.id.actionNewHabitFragment)
        }

        observeViewModel()
        // dibaca dari database (Room) setiap dashboard ditampilkan
        viewModel.refresh()
    }

    private fun observeViewModel() {
        viewModel.habitsLD.observe(viewLifecycleOwner, Observer {
            habitAdapter.updateHabitList(it)
            binding.txtEmpty.visibility = if (it.isEmpty()) View.VISIBLE else View.GONE
        })
    }
}
