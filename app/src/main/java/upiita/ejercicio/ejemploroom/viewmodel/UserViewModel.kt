package upiita.ejercicio.ejemploroom.viewmodel

import UserRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import upiita.ejercicio.ejemploroom.model.Usuario

class UserViewModel(private val repository: UserRepository) : ViewModel() {

    private val _users = MutableStateFlow<List<Usuario>>(emptyList())
    val users: StateFlow<List<Usuario>> get() = _users

    private val _selectedUser = MutableStateFlow<Usuario?>(null)
    val selectedUser: StateFlow<Usuario?> get() = _selectedUser

    fun loadUsers() {
        viewModelScope.launch {
            _users.value = repository.getAll()!!
        }
    }

    fun addUser(user: Usuario) {
        viewModelScope.launch {
            repository.insert(user)
            loadUsers()
        }
    }

    fun findUserByEmail(email: String) {
        viewModelScope.launch {
            _selectedUser.value = repository.findByEmail(email)
        }
    }

    fun findUserByName(name: String) {
        viewModelScope.launch {
            _selectedUser.value = repository.findByName(name)
        }
    }

    fun findUserByStudentId(studentId: String) {
        viewModelScope.launch {
            _selectedUser.value = repository.findByStudentId(studentId)
        }
    }
}