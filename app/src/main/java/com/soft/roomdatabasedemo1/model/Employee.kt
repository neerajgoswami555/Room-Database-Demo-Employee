package com.soft.roomdatabasedemo1.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// STEP 1: ENTITY = a table.
// Each property is a column, and each Employee object is one row.
@Entity(tableName = "employees")
data class Employee(
    // Unique id of the row. We pass 0 and Room generates 1, 2, 3...
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val department: String,
    val salary: Int,
)
