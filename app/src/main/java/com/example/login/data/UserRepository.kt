package com.example.login.data

class UserRepository(private val userDao: UserDao){

    suspend fun insertUser(user: UserEntity){
        userDao.insertUser(user)
    }

    suspend fun login(correo: String, contrasena: String): UserEntity? {
        return userDao.getUserByCredentials(correo, contrasena)
    }

    suspend fun getAllUsers(): List<UserEntity>{
        return userDao.getAllUsers()
    }

}