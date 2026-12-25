package com.soft.roomdatabasedemo1.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.soft.roomdatabasedemo1.model.Employee
import kotlinx.coroutines.flow.Flow

// STEP 2: DAO (Data Access Object) = the operations on the table.
// We only write the interface. Room generates the real code when the app is built.
@Dao
interface EmployeeDao {

    // suspend: runs in a coroutine, so the main thread is never blocked.
    @Insert
    suspend fun insert(employee: Employee)

    // Room finds the row with the same id and replaces its other columns.
    @Update
    suspend fun update(employee: Employee)

    // Room finds the row to delete by its primary key (id).
    @Delete
    suspend fun delete(employee: Employee)

    // Flow: sends a new list automatically every time the table changes.
    // DESC: the newest employee comes first.
    @Query("SELECT * FROM employees ORDER BY id DESC")
    fun getAll(): Flow<List<Employee>>
}
