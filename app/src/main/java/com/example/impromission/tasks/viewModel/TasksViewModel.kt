package com.example.impromission.tasks.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.impromission.AppDatabase
import com.example.impromission.account.SessionManager
import com.example.impromission.tasks.db.TaskEntity
import com.example.impromission.tasks.db.TasksRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class TasksViewModel(app: Application) : AndroidViewModel(app) {
    private val userId: Long? = SessionManager(app).currentUserId()
    private val repo: TasksRepository
    val allTasks: LiveData<List<TaskEntity>>
    val isLoggedIn: Boolean get() = userId != null

    // Состояние редактора заметки: id текущей заметки и последний введённый текст
    private val saveMutex = Mutex()
    private var editingId: Long = -1L
    private var pendingTitle: String = ""
    private var pendingDescription: String = ""

    init {
        val dao = AppDatabase.getDb(app).taskDao()
        repo = TasksRepository(dao, userId ?: -1L)
        allTasks = repo.allTasks
    }

    fun getTaskById(id: Long): LiveData<TaskEntity> = repo.getTaskById(id)

    // Задаёт, какую заметку редактируем: -1L значит новая заметка
    fun startEditing(taskId: Long) {
        editingId = taskId
    }

    // Сохраняет введённый текст по очереди, без дублей и потерянных символов
    fun saveContent(title: String, description: String) {
        if (userId == null) return
        pendingTitle = title
        pendingDescription = description
        viewModelScope.launch {
            saveMutex.withLock {
                if (pendingTitle.isBlank() && pendingDescription.isBlank()) {
                    if (editingId != -1L) {
                        repo.deleteById(editingId)
                        editingId = -1L
                    }
                    return@withLock
                }
                val id = editingId
                if (id == -1L) {
                    editingId = repo.add(
                        TaskEntity(title = pendingTitle, description = pendingDescription)
                    )
                } else {
                    repo.updateContent(id, pendingTitle, pendingDescription)
                }
            }
        }
    }

    fun addTask(task: TaskEntity): LiveData<Long> {
        val result = MutableLiveData<Long>()
        if (userId == null) {
            result.value = -1L
            return result
        }
        viewModelScope.launch(Dispatchers.IO) {
            val newId = repo.add(task)
            result.postValue(newId)
        }
        return result
    }

    fun deleteTask(task: TaskEntity) = viewModelScope.launch {
        if (userId != null) repo.delete(task)
    }
}
