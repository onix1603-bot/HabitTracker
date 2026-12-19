package com.ubaya.habittracker.view

import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.databinding.BindingAdapter
import com.google.android.material.card.MaterialCardView
import com.google.android.material.progressindicator.LinearProgressIndicator
import com.ubaya.habittracker.R



@BindingAdapter("habitIcon")
fun setHabitIcon(view: ImageView, iconName: String?) {
    view.setImageResource(HabitIcons.getResId(iconName ?: ""))
}



@BindingAdapter("completed")
fun setProgressCompleted(view: LinearProgressIndicator, completed: Boolean) {
    val colorRes = if (completed) R.color.habit_green else R.color.habit_purple
    view.setIndicatorColor(ContextCompat.getColor(view.context, colorRes))
}



@BindingAdapter("completedStroke")
fun setCompletedStroke(view: MaterialCardView, completed: Boolean) {
    view.strokeColor = ContextCompat.getColor(view.context, R.color.habit_green)
    view.strokeWidth = if (completed) (3 * view.resources.displayMetrics.density).toInt() else 0
}
