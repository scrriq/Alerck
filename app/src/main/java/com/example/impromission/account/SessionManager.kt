package com.example.impromission.account

import android.content.Context
import com.example.impromission.account.db.UserEntity

// Хранит вход вошедшего пользователя между запусками приложения
class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun currentUserId(): Long? {
        val id = prefs.getLong(KEY_ID, 0L)
        return if (id > 0L) id else null
    }

    fun currentUser(): UserEntity? {
        val id = currentUserId() ?: return null
        return UserEntity(
            id = id,
            login = prefs.getString(KEY_LOGIN, "") ?: "",
            email = prefs.getString(KEY_EMAIL, "") ?: "",
            passwordHash = "",
            salt = ""
        )
    }

    fun save(user: UserEntity) {
        prefs.edit()
            .putLong(KEY_ID, user.id)
            .putString(KEY_LOGIN, user.login)
            .putString(KEY_EMAIL, user.email)
            .apply()
    }

    fun clear() {
        prefs.edit().clear().apply()
    }

    private companion object {
        const val PREFS_NAME = "user_session"
        const val KEY_ID = "user_id"
        const val KEY_LOGIN = "user_login"
        const val KEY_EMAIL = "user_email"
    }
}
