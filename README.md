# 📚 Library Management System

A full-stack **Library Management System** built using **Spring Boot, Spring Security, Thymeleaf, and MySQL**. The application helps libraries efficiently manage books, members, and book issuing/returning operations through a secure and user-friendly web interface.

---

## 🚀 Features

### 🔐 Authentication & Authorization

* Secure login using **Spring Security**
* Role-based access control:

  * **Admin** – Full access to the system
  * **Librarian** – Limited management access
* Custom login page
* Logout functionality

### 📚 Book Management

* Add new books
* Update book information
* Delete books
* Search books by title
* View all books

### 👥 Member Management

* Add new members
* Update member information
* Delete members
* Search members
* View all registered members

### 🔄 Issue & Return Management

* Issue books to members
* Return issued books
* Track issued books
* Automatic book quantity update when books are issued or returned
* Prevent issuing books that are out of stock

### ✅ Validation

* Form validation using Jakarta Bean Validation
* Prevent empty fields and invalid data entries
* User-friendly error messages

### 🎨 User Interface

* Responsive design using Bootstrap 5
* Professional dashboard
* Modern navigation bar
* Attractive cards and tables
* User-friendly experience

---

## 🛠️ Technologies Used

| Technology      | Purpose                        |
| --------------- | ------------------------------ |
| Java 21         | Programming Language           |
| Spring Boot     | Backend Framework              |
| Spring Data JPA | Database Operations            |
| Spring Security | Authentication & Authorization |
| Thymeleaf       | Server-side Templating         |
| MySQL           | Database                       |
| Bootstrap 5     | Frontend UI                    |
| Maven           | Dependency Management          |
| Eclipse IDE     | Development Environment        |
| Git & GitHub    | Version Control                |

---

## 🏗️ Project Architecture

```text
Client (Browser)
        ↓
Spring Boot Controllers
        ↓
Service / Business Logic
        ↓
Spring Data JPA Repositories
        ↓
MySQL Database
```

---

## 📂 Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.fahad.library
│   │       ├── controller
│   │       ├── model
│   │       ├── repository
│   │       ├── config
│   │       └── LibraryManagementWebApplication.java
│   │
│   └── resources
│       ├── static
│       │   ├── css
│       │   └── images
│       ├── templates
│       │   ├── login.html
│       │   ├── index.html
│       │   ├── books.html
│       │   ├── members.html
│       │   ├── issues.html
│       │   └── error.html
│       └── application.properties
```

---

## 🗄️ Database Tables

### Books Table

* book_id
* title
* author
* category
* quantity

### Members Table

* member_id
* name
* email
* phone

### Issues Table

* issue_id
* book_id
* member_id
* issue_date
* return_date
* returned

---

## 📸 Screenshots

### Login Page

*<img width="1365" height="601" alt="image" src="https://github.com/user-attachments/assets/ea89c4d6-7b03-403e-be7b-ddc45748128a" />*


### Dashboard

*<img width="1365" height="599" alt="image" src="https://github.com/user-attachments/assets/94e616d0-2316-461c-99e6-0c6afeba6bb8" />*


### Books Management

*<img width="1365" height="602" alt="image" src="https://github.com/user-attachments/assets/6e9ba4c5-9fe2-411a-8a6c-6fdb6c81076e" />*


### Members Management

*<img width="1365" height="598" alt="image" src="https://github.com/user-attachments/assets/3ddb7342-4348-4f00-82c9-aa2a21c9c5e9" />*


### Issue Management

*<img width="1365" height="603" alt="image" src="https://github.com/user-attachments/assets/c16dbd58-f0a5-486c-8b92-220fa58ee99e" />*


---

## ⚙️ Installation & Setup

### 1. Clone Repository

```bash
git clone https://github.com/Fahad035/Library-Management-System.git
```

### 2. Navigate to Project

```bash
cd Library-Management-System
```

### 3. Create MySQL Database

```sql
CREATE DATABASE library_db;
```

### 4. Configure Database

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/library_db
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 5. Run Application

Using Maven:

```bash
mvn spring-boot:run
```

Or run:

```text
LibraryManagementWebApplication.java
```

from Eclipse IDE.

---

## 🔐 Default Login Credentials

### Admin

```text
Username : admin
Password : admin123
```

### Librarian

```text
Username : librarian
Password : lib123
```

---

## 🌟 Future Enhancements

* Email Notifications
* Fine/Penalty Management
* PDF Report Generation
* Export Data to Excel
* User Registration System
* Dashboard Analytics
* REST API Implementation
* Docker Deployment
* Cloud Deployment

---

## 🎥 Demo Video

A complete demonstration video of the project is available on LinkedIn showcasing:

* Login Authentication
* Dashboard
* Book Management
* Member Management
* Issue and Return System
* Search Functionality
* Security Features

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome.

Feel free to fork this repository and submit a pull request.

---

## 👨‍💻 Author

**Md Fahad**

* GitHub: https://github.com/Fahad035
  
* LinkedIn: https://www.linkedin.com/in/md-fahad-71505a2b6

---

## ⭐ Support

If you found this project useful, please consider giving it a ⭐ on GitHub.

---

## 📄 License

This project is developed for educational and portfolio purposes.
