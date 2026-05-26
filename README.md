# Smart University Campus Management System

This is a Java Swing-based desktop application developed as a semester project for Object-Oriented Programming. The system is designed to manage basic university operations such as students, courses, departments, classrooms, facilities, transport, and emergency services.

The project demonstrates the use of core OOP concepts and GUI development in Java.

---

## Features

### Student Management
- Add and delete student records
- Store student details like ID, name, major, semester, and address
- Enroll students in courses

### Course Management
- Add and delete courses
- Assign instructor and timing
- View enrolled students in each course

### Department Management
- Create departments
- Assign courses to departments
- Generate department reports

### Facility Management
- Manage library, cafeteria, and hostel
- Calculate basic operational cost

### Classroom Management
- Add classrooms with capacity
- Mark classrooms as available or busy

### Campus Map
- Simple visual layout of campus buildings
- Shows status of different areas

### Timetable System
- Auto-generate timetable from added courses
- Manual clear and update options

### Emergency System
- Includes Medical, Security, Fire, and General alerts
- Sends notifications to relevant services

### Transport System
- Displays bus routes and schedules
- Basic route timing information

### Data Storage
- Data is saved using Java Serialization
- Data is stored in .dat files locally

---

## Object-Oriented Programming Concepts Used

- Inheritance
- Abstraction
- Encapsulation
- Polymorphism
- Interfaces
- Generics
- Composition
- Serialization

---

## Technologies Used

- Java
- Java Swing
- NetBeans IDE
- File handling using Object Serialization

---

## Project Structure

src/
- interfaces/
- models/
- repository/
- utils/
- ui/
- Main.java

---

## How to Run

- Open the project in NetBeans or any Java IDE
- Build the project
- Run Main.java

---

## Note

This project was developed for academic purposes to demonstrate OOP concepts in Java. Data is stored locally using serialization (.dat files).