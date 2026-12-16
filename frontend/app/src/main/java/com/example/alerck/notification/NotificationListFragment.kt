package com.example.alerck.notification

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.alerck.AppDatabase
import com.example.alerck.databinding.FragmentNotificationListBinding
import com.example.alerck.notification.adapter.NotificationAdapter
import com.example.alerck.notification.db.NotificationRepository
import com.example.alerck.notification.viewModel.NotificationViewModel
import com.example.alerck.notification.viewModel.NotificationViewModelFactory

class NotificationListFragment : Fragment() {
    private lateinit var viewModel: NotificationViewModel
    lateinit var binding: FragmentNotificationListBinding
    private val adapter = NotificationAdapter()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentNotificationListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        Log.d("FragHa", "Фрагмент создан")
        initRcView()
        initDb()
    }

    private fun initRcView(){
        binding.apply{
            notificationRcView.layoutManager = LinearLayoutManager(activity)
            notificationRcView.adapter = adapter
        }
    }

    private fun initDb(){
        val dao = AppDatabase.getDb(requireContext()).notificationDao() // init Dao
        val repo = NotificationRepository(dao)
        viewModel = ViewModelProvider(
            this,
            NotificationViewModelFactory(repo)
        )[NotificationViewModel::class.java]

        viewModel.notifications.observe(viewLifecycleOwner){list ->
            adapter.submitList(list)
        }
    }

    companion object {
        @JvmStatic
        fun newInstance() = NotificationListFragment()
    }
}