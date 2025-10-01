package com.example.koindependencyinjectionexample

class UserService {
    private val users = mutableListOf<String>()

    fun addUser(name: String) {
        users.add(name)
    }

    fun getUserCount(): Int {
        return users.size
    }

    fun getAllUsers(): List<String> {
        return users.toList()
    }
}