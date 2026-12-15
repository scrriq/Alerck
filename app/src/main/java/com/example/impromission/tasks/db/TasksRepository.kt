package com.example.impromission.tasks.db

import androidx.lifecycle.LiveData

// Заметки текущего пользователя. Все запросы ограничены его userId
class TasksRepository(
    private val dao: TaskDao,
    private val userId: Long
) {
    val allTasks : LiveData<List<TaskEntity>> = dao.getAll(userId)

    fun getTaskById(id: Long): LiveData<TaskEntity> = dao.getById(id, userId)

    suspend fun add(task: TaskEntity): Long = dao.insert(task.copy(userId = userId))

    suspend fun update(task: TaskEntity) = dao.update(task)

    suspend fun delete(task: TaskEntity) = dao.delete(task)
}
