package com.soft.roomdatabasedemo1.repository

import com.soft.roomdatabasedemo1.data.EmployeeDao
import com.soft.roomdatabasedemo1.model.Employee
import kotlinx.coroutines.flow.Flow

// STEP 4: REPOSITORY = the only class the ViewModel asks for employee data.
// Today the data comes from Room. If you add an API later, only this file has to change.
class EmployeeRepository(private val dao: EmployeeDao) {

    val employees: Flow<List<Employee>> = dao.getAll()

    suspend fun add(employee: Employee) = dao.insert(employee)

    suspend fun update(employee: Employee) = dao.update(employee)

    suspend fun delete(employee: Employee) = dao.delete(employee)
}
