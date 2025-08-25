# 🎓 Student Management System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![JSP](https://img.shields.io/badge/JSP-007396?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Tomcat](https://img.shields.io/badge/Tomcat-F8DC75?style=for-the-badge&logo=apachetomcat&logoColor=black)

---

## 📖 Description
The **Student Management System** is a web-based application that enables administrators to manage student records effectively.  
It provides secure authentication, full **CRUD** operations, and search functionality for easy student management.

---

## ✨ Features
- 🔑 **Admin Authentication** – Secure login for administrators  
- ➕ **Add Student** – Create new student records  
- 📋 **View Students** – Display all students in tabular format  
- ✏️ **Update Student** – Modify student details  
- ❌ **Delete Student** – Remove records  
- 🔍 **Search Functionality** – Search by name, course, or roll number  

---

## 🛠️ Technology Stack
- **Backend**: Java Servlets  
- **Frontend**: JSP, HTML, CSS  
- **Database**: MySQL  
- **Build Tool**: Apache Maven  
- **Server**: Apache Tomcat  

---

## 📋 Prerequisites
Make sure you have the following installed:
- ☕ **Java JDK 8+**  
- ⚙️ **Apache Maven**  
- 🌐 **Apache Tomcat 9** (recommended)  
- 🗄️ **MySQL Server** (or XAMPP)  
- 💻 **IDE**: Eclipse / IntelliJ IDEA / VS Code  

---

## ⚙️ Installation & Setup

### 1️⃣ Clone the Repository
```bash
git clone <your-repository-url>
cd StudentManagementSystem
```
2️⃣ Database Setup
Start MySQL Server

Create the database:
```bash
sql
CREATE DATABASE studentmanagementsystem;
Import the provided database.sql:
```
Command Line:

```bash
mysql -u root -p studentmanagementsystem < database.sql
GUI (phpMyAdmin/MySQL Workbench):

Select studentmanagementsystem → Import → Upload database.sql

This creates the required tables and a default admin user.
```
3️⃣ Configure Database Connection

src/main/java/com/student/dao/StudentDao.java

Update credentials:

java
private String jdbcURL = "jdbc:mysql://localhost:3306/studentmanagementsystem?useSSL=false";
private String jdbcUsername = "root";
private String jdbcPassword = "your_mysql_password"; // Change this
⚠️ If using XAMPP, default password is "" (empty string).

4️⃣ Build & Deploy
Build with Maven:

```bash
mvn clean package
Copy the generated WAR file:

target/StudentManagementSystem.war → TOMCAT_HOME/webapps/
Start Tomcat → App will auto-deploy.
```

🚀 Usage
Open in browser:

```bash
http://localhost:8080/StudentManagementSystem/login
Default Admin Login
Username: admin

Password: admin123
```

📂 Project Structure
```bash
StudentManagementSystem/
│── src/main/java/com/student/
│   ├── dao/        # Database access
│   ├── model/      # Student models
│   ├── servlet/    # Controllers
│── src/main/webapp/
│   ├── WEB-INF/    # Config files
│   ├── jsp/        # JSP views
│   ├── css/        # Stylesheets
│── database.sql    # DB schema & seed data
│── pom.xml         # Maven dependencies
```

👤 Default Admin

Username: admin
Password: admin123

📜 License

This project is licensed under the MIT License.
You are free to use, modify, and distribute this project with attribution.

🤝 Contributing

Pull requests are welcome!
If you’d like to contribute:

Fork the repository

Create a new branch (feature-branch)

Commit your changes

Push to your branch

Open a Pull Request
