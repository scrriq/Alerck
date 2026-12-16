package com.example.impromission.tasks.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface TaskDao{
    @Query("SELECT * FROM tasks WHERE userId = :userId ORDER BY id DESC")
    fun getAll(userId: Long) : LiveData<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE id = :id AND userId = :userId")
    fun getById(id: Long, userId: Long): LiveData<TaskEntity>

    @Insert
    suspend fun insert(task: TaskEntity): Long

    @Query("UPDATE tasks SET title = :title, description = :description WHERE id = :id AND userId = :userId")
    suspend fun updateContent(id: Long, userId: Long, title: String, description: String)

    @Query("DELETE FROM tasks WHERE id = :id AND userId = :userId")
    suspend fun deleteById(id: Long, userId: Long)

    @Delete
    suspend fun delete(task: TaskEntity)
}
