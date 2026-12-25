package com.soft.roomdatabasedemo1.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.soft.roomdatabasedemo1.data.EmployeeDatabase
import com.soft.roomdatabasedemo1.model.Employee
import com.soft.roomdatabasedemo1.repository.EmployeeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// STEP 5: VIEWMODEL = calls the repository and gives the list to the screen.
class EmployeeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository =
        EmployeeRepository(EmployeeDatabase.getInstance(application).employeeDao())

    val employees: StateFlow<List<Employee>> = repository.employees
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun add(name: String, department: String, salary: Int) {
        viewModelScope.launch {
            repository.add(Employee(name = name, department = department, salary = salary))
        }
    }

    fun update(employee: Employee) {
        viewModelScope.launch {
            repository.update(employee)
        }
    }

    fun delete(employee: Employee) {
        viewModelScope.launch {
            repository.delete(employee)
        }
    }
}
