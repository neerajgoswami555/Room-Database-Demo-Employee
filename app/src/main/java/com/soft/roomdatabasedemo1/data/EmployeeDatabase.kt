package com.soft.roomdatabasedemo1.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.soft.roomdatabasedemo1.model.Employee

// STEP 3: DATABASE = connects the entities (tables) and the DAOs.
// If you change Employee later, increase the version and add a migration.
@Database(entities = [Employee::class], version = 1, exportSchema = false)
abstract class EmployeeDatabase : RoomDatabase() {

    abstract fun employeeDao(): EmployeeDao

    // Room calls onCreate only once: when the database file is created for the first time.
    // So the sample rows are not added again on the next app start.
    private object AddSampleData : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            for (employee in sampleEmployees) {
                db.execSQL(
                    "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)",
                    arrayOf<Any>(employee.name, employee.department, employee.salary),
                )
            }
        }
    }

    companion object {
        @Volatile
        private var instance: EmployeeDatabase? = null

        // Opening a database is expensive, so the whole app shares one instance.
        fun getInstance(context: Context): EmployeeDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    EmployeeDatabase::class.java,
                    "employee_database.db", // file name on the phone
                ).addCallback(AddSampleData).build().also { instance = it }
            }
    }
}
