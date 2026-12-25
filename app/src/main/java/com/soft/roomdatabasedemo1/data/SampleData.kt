package com.soft.roomdatabasedemo1.data

import com.soft.roomdatabasedemo1.model.Employee


private val names = listOf(
    "Aarav Sharma", "Ananya Iyer", "Rohan Mehta", "Priya Nair", "Vikram Singh",
    "Sneha Reddy", "Arjun Patel", "Kavya Rao", "Rahul Verma", "Meera Joshi",
    "Karan Malhotra", "Divya Menon", "Aditya Kulkarni", "Pooja Gupta", "Sanjay Kumar",
    "Neha Chopra", "Manish Yadav", "Ritu Agarwal", "Suresh Babu", "Lakshmi Pillai",
    "Nikhil Desai", "Swati Mishra", "Deepak Chauhan", "Anjali Bhat", "Harish Gowda",
    "Shreya Ghosh", "Amit Saxena", "Nandini Hegde", "Varun Kapoor", "Isha Bansal",
    "Prakash Shetty", "Tanvi Deshmukh", "Gaurav Tiwari", "Aishwarya Raman", "Mohit Arora",
    "Sunita Das", "Rajesh Khanna", "Bhavna Shah", "Siddharth Jain", "Pallavi Naik",
    "Imran Khan", "Fatima Sheikh", "Joseph Mathew", "Maria Fernandes", "Gurpreet Kaur",
    "Harpreet Gill", "Tarun Bose", "Rekha Pandey", "Ashwin Krishnan", "Komal Thakur",
)


private val departments = listOf("Engineering", "Design", "HR", "Finance", "Sales")


/** 50 employees for trying the app. The salary runs from 30,000 up to 79,000. */
val sampleEmployees: List<Employee> = names.mapIndexed { index, name ->
    Employee(
        name = name,
        department = departments[index % departments.size],
        salary = 150_000 + index * 1_000,
    )
}
