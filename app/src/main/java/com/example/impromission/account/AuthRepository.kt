package com.example.impromission.account

import android.content.Context
import android.util.Patterns
import com.example.impromission.AppDatabase
import com.example.impromission.account.db.UserDao
import com.example.impromission.account.db.UserEntity
import java.security.MessageDigest
import java.security.SecureRandom

sealed class AuthResult {
    data class Success(val user: UserEntity) : AuthResult()
    data class Error(val message: String) : AuthResult()
}

// Регистрация и вход. Пароль хранится только как SHA-256 хеш с солью
class AuthRepository(
    context: Context,
    private val userDao: UserDao = AppDatabase.getDb(context).userDao(),
    private val session: SessionManager = SessionManager(context)
) {
    fun currentUser(): UserEntity? = session.currentUser()

    // Регистрация: логин, почта, пароль
    suspend fun signUp(login: String, email: String, password: String): AuthResult {
        val cleanLogin = login.trim().lowercase()
        val cleanEmail = email.trim().lowercase()
        if (cleanLogin.length < 3) return AuthResult.Error("Логин должен быть не короче 3 символов")
        if (!Patterns.EMAIL_ADDRESS.matcher(cleanEmail).matches()) {
            return AuthResult.Error("Введите корректную почту")
        }
        if (password.length < 4) return AuthResult.Error("Пароль должен быть не короче 4 символов")
        if (userDao.findByLogin(cleanLogin) != null) return AuthResult.Error("Такой логин уже занят")
        if (userDao.findByEmail(cleanEmail) != null) return AuthResult.Error("Эта почта уже занята")

        val salt = generateSalt()
        val user = UserEntity(
            login = cleanLogin,
            email = cleanEmail,
            passwordHash = hash(password, salt),
            salt = salt
        )
        val id = userDao.insert(user)
        val saved = user.copy(id = id)
        session.save(saved)
        return AuthResult.Success(saved)
    }

    // Вход: логин и пароль
    suspend fun signIn(login: String, password: String): AuthResult {
        val cleanLogin = login.trim().lowercase()
        if (cleanLogin.isEmpty() || password.isEmpty()) {
            return AuthResult.Error("Введите логин и пароль")
        }
        val user = userDao.findByLogin(cleanLogin)
            ?: return AuthResult.Error("Пользователь не найден")
        if (hash(password, user.salt) != user.passwordHash) {
            return AuthResult.Error("Неверный пароль")
        }
        session.save(user)
        return AuthResult.Success(user)
    }

    fun logout() = session.clear()

    private fun generateSalt(): String {
        val bytes = ByteArray(16)
        SecureRandom().nextBytes(bytes)
        return bytes.toHex()
    }

    private fun hash(password: String, salt: String): String =
        MessageDigest.getInstance("SHA-256")
            .digest((salt + password).toByteArray())
            .toHex()

    private fun ByteArray.toHex(): String = joinToString("") { "%02x".format(it) }
}
