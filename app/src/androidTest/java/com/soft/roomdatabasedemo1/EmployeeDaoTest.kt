package com.soft.roomdatabasedemo1

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.soft.roomdatabasedemo1.data.EmployeeDatabase
import com.soft.roomdatabasedemo1.model.Employee
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

/** Runs on a phone or emulator, using a temporary database that lives only in memory. */
@RunWith(AndroidJUnit4::class)
class EmployeeDaoTest {

    private val database = Room.inMemoryDatabaseBuilder(
        InstrumentationRegistry.getInstrumentation().targetContext,
        EmployeeDatabase::class.java,
    ).build()
    private val dao = database.employeeDao()

    @After
    fun close() = database.close()

    @Test
    fun insertUpdateDelete() = runBlocking {
        dao.insert(Employee(name = "Asha", department = "Engineering", salary = 90000))
        val saved = dao.getAll().first().single()
        assertEquals("Asha", saved.name)

        dao.update(saved.copy(salary = 95000))
        assertEquals(95000, dao.getAll().first().single().salary)

        dao.delete(saved)
        assertEquals(emptyList<Employee>(), dao.getAll().first())
    }
}
