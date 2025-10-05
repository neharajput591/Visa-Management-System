# 🌐 Visa Management System  
[![Java](https://img.shields.io/badge/Java-24-blue.svg)](https://www.oracle.com/java/)  
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.5-brightgreen.svg)](https://spring.io/projects/spring-boot)  
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Server%20Side%20Templating-orange.svg)](https://www.thymeleaf.org/)  
[![MySQL](https://img.shields.io/badge/Database-MySQL-blue.svg)](https://www.mysql.com/)

---

## 📝 Overview

The **Visa Management System** is a comprehensive, web-based platform designed to **simplify and digitize the visa application process** for both users and administrators.  

Built using **HTML**, **CSS**, **Java**, **Spring Boot**, **Thymeleaf**, and **MySQL**, this system enables:
- Applicants to **apply for visas**, **track application progress**, and **manage payments**.  
- Administrators to **review applications**, **update charges**, **manage users**, and **monitor reports** through an intuitive dashboard.

This project is suitable for **academic use**, **real-world deployment**, or as a **Spring Boot portfolio project**.

---

## ✨ Key Features

### 👤 **User Features**
- 📝 **Visa Application** – Apply online for different visa types with ease.  
- 📄 **Application History** – View all past and ongoing visa applications.  
- ⏱ **Real-time Status Tracking** – Monitor the progress of submitted applications.  
- 💳 **Secure Payments** – Make payments for application processing directly from the portal.  
- 📅 **Visa Extension** – Request for visa extensions through a structured form.

### 🛠️ **Admin Features**
- 🔐 **Authentication & Access Control**  
- 🧾 **Manage Applications** – Approve, reject, or update applications.  
- 💰 **Charges Management** – Add or modify country-wise and visa-type charges.  
- 📊 **Reports Dashboard** – View payments, user records, and application analytics.  
- 📨 **Status Updates** – Inform users about updates in their application lifecycle.

---

## 🧰 Tech Stack

| Layer              | Technology Used                  |
|---------------------|----------------------------------|
| **Frontend**        | HTML5, CSS3, Thymeleaf           |
| **Backend**         | Java 17, Spring Boot 3.x        |
| **Database**        | MySQL                           |
| **Template Engine** | Thymeleaf                       |
| **Build Tool**      | Maven                           |
| **Server**          | Embedded Tomcat (via Spring Boot)|

---

## 🏗️ System Architecture

            +------------------------+
            |      Frontend UI       |
            |   (HTML, CSS, Thymeleaf) |
            +-----------+------------+
                        |
                        v
            +------------------------+
            |   Spring Boot Backend  |
            | (Controllers, Services)|
            +-----------+------------+
                        |
                        v
            +------------------------+
            |        MySQL DB        |
            +------------------------+

---

## 📁 Project Structure

VisaManagementSystem/
├── src/
│ ├── main/
│ │ ├── java/com/example/visamanagementsystem/
│ │ │ ├── controller/ # Web controllers (HTTP endpoints)
│ │ │ ├── model/ # Entity classes
│ │ │ ├── repository/ # Spring Data JPA repositories
│ │ │ ├── service/ # Business logic
│ │ │ └── VisaManagementSystemApplication.java
│ │ ├── resources/
│ │ │ ├── static/ # CSS, JS, Images
│ │ │ ├── templates/ # Thymeleaf templates (HTML)
│ │ │ └── application.properties
│ └── test/
├── pom.xml
├── README.md
└── .gitignore

---

## 🛠️ Installation & Setup Guide

### 1️⃣ **Clone the Repository**

```bash
git clone https://github.com/your-username/visa-management-system.git
cd visa-management-system

### 2️⃣ **Set Up MySQL Database**

1.  Open MySQL Workbench / CLI.

2.  Create a database:

    CREATE DATABASE visa;

3.  Update application.properties:
    
    spring.datasource.url=jdbc:mysql://localhost:3306/visa
    spring.datasource.username=root
    spring.datasource.password=yourpassword
    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true
    spring.thymeleaf.cache=false

###  **3️⃣ Build and Run the Application**

    mvn clean install
    mvn spring-boot:run

The application will start at 👉 http://localhost:2111


###  🧪 Usage

1.  Open the application in your browser.

2.  Register as a user or log in as an admin.

3.  Explore available features:

    Apply for visas 📝

    Track applications ⏱

    Make payments 💳

    Manage charges and data (Admin) ⚙️


🚀 Future Enhancements

    🔐 Role-Based Access Control (RBAC) with Spring Security

    📨 Email & SMS Notifications for application updates

    📡 REST API Endpoints for third-party integration

    🌍 Multi-language support

    📱 Responsive design for mobile & tablets

    💳 Payment Gateway Integration (e.g., Razorpay/Stripe)

## 👤 Author

**Neha Rajput**  
💻 Passionate about building modern web applications using Java and Spring Boot.  
📚 Focused on creating efficient, user-friendly, and scalable solutions.

