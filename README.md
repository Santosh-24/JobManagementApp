# Job Management Application

A full-stack job management application built with **React (frontend)** and **Spring Boot (backend)**.

---

## 🚀 Tech Stack
### Frontend
- React
- Axios (for API calls)
- React Router
- Tailwind / Bootstrap (if used)

### Backend
- Spring Boot
- Spring Security with JWT Authentication
- Spring Data JPA / Hibernate
- MySQL / PostgreSQL (or your DB)

---

## 📂 Project Structure
```
JobsManagementApplication/
│── JobApp_ReactUI/      # Frontend React app
│── JobApp_Spring_BE/    # Backend Spring Boot app
│── .gitignore
│── README.md
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/<your-username>/JobsManagementApplication.git
cd JobsManagementApplication
```

---

### 2️⃣ Backend (Spring Boot)
```bash
cd JobApp_Spring_BE
mvn spring-boot:run
```
- App will run at: `http://localhost:8080`

---

### 3️⃣ Frontend (React)
```bash
cd JobApp_ReactUI
npm install
npm start
```
- App will run at: `http://localhost:3000`

---

## 🔐 Authentication
- User registration with **BCrypt password hashing**
- JWT-based login for stateless authentication
- Role-based authorization for endpoints

---

## 🎯 Features
- User Registration & Login
- Create / Update / Delete Jobs
- View All Jobs
- Secure API with JWT
- Responsive UI

---

## 🤝 Contributing
Pull requests are welcome! For major changes, please open an issue first.

---

## 📜 License
This project is licensed under the MIT License.
