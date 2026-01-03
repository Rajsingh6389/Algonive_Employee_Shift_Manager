# Algonive Employee Shift Manager

A backend-based Employee Shift Management System developed as part of the **Java Programming Internship at Algonive**.  
This application helps small teams efficiently manage employee work shifts through a centralized system.

---

## 📌 Problem Statement

Managing employee shifts manually can lead to scheduling conflicts, miscommunication, and inefficiency.  
This project provides a structured solution where administrators can assign shifts and employees can easily view their schedules.

---

## 🚀 Features

### Admin
- Register and login
- Create work shifts
- Assign shifts to employees
- View all created shifts

### Employee
- Register and login
- View assigned shifts only

---

## 🛠️ Tech Stack

- **Backend:** Java, Spring Boot
- **Database:** MySQL
- **ORM:** Spring Data JPA (Hibernate)
- **API Testing:** Postman
- **Build Tool:** Maven

---

## 🗂️ Project Structure


---

## 🗄️ Database Design

### `users` Table
| Field | Description |
|------|-------------|
| id | Primary Key |
| name | User name |
| email | Unique email |
| password | User password |
| role | ADMIN / EMPLOYEE |

### `shifts` Table
| Field | Description |
|------|-------------|
| id | Primary Key |
| shift_date | Shift date |
| start_time | Shift start time |
| end_time | Shift end time |
| user_id | Foreign key (users) |

---

## ▶️ How to Run the Project

1. Clone the repository  
   ```bash
   git clone https://github.com/Rajsingh6389/Algonive_Employee_Shift_Manager.git
