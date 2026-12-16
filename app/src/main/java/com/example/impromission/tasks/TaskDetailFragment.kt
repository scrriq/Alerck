package com.example.impromission.tasks

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.impromission.databinding.FragmentTaskDetailBinding
import com.example.impromission.tasks.viewModel.TasksViewModel

class TaskDetailFragment : Fragment() {
    private lateinit var binding: FragmentTaskDetailBinding
    private val vm: TasksViewModel by viewModels()
    private var autoFill = false
    private var loaded = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTaskDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.backButton.setOnClickListener {
            findNavController().navigateUp()
        }

        val taskId = arguments?.getLong("taskId", -1L) ?: -1L
        vm.startEditing(taskId)
        setupTextWatchers()

        if (taskId != -1L) {
            vm.getTaskById(taskId).observe(viewLifecycleOwner) { task ->
                if (!loaded && task != null) {
                    loaded = true
                    autoFill = true
                    binding.editTitle.setText(task.title)
                    binding.editDescription.setText(task.description)
                    autoFill = false
                }
            }
        }
    }

    private fun setupTextWatchers() {
        val watcher = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                if (!autoFill) {
                    vm.saveContent(
                        binding.editTitle.text.toString(),
                        binding.editDescription.text.toString()
                    )
                }
            }
            override fun beforeTextChanged(s: CharSequence?, st: Int, c: Int, a: Int) {}
            override fun onTextChanged(s: CharSequence?, st: Int, b: Int, c: Int) {}
        }
        binding.editTitle.addTextChangedListener(watcher)
        binding.editDescription.addTextChangedListener(watcher)
    }

    companion object {
        @JvmStatic
        fun newInstance() = TaskDetailFragment()
    }
}
