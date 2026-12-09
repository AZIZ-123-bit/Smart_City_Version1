# Smart City – City Guide Web Application

*Fullstack App with Admin Dashboard | Java, MySQL, MongoDB, HTML/CSS/JavaScript*

Smart City is a web application that works as a guide for a city. Visitors, students and tourists can browse places, look for jobs and reserve tickets for sport events, while an administrator manages all the information shown on the site.

---
NB: to run the project you only need Docker Desktop. After extracting the project, open a terminal in the project folder (the one that contains docker-compose.yml) and run: 1- docker compose up --build, 2- open http://localhost:8082 in your browser. To stop it, run docker compose down.

Demo accounts: administrator admin@city.com / admin123, user user@city.com / user123.

## Features

### General

- Home page and six modules: Administration, Tourism, Student, Sport events, Jobs, Business.
- Account creation, sign in and sign out.
- Admin page for managing places, events, jobs and users.
- Clean design with the Cardiff Met look.

### Functionalities

- Browse and search hotels, restaurants, attractions, universities, schools, libraries and business centres.
- Search job offers by title, employer or field.
- Reserve 1 to 6 tickets for a sport event and cancel them in My tickets.
- Role-based access (users and admins).

### Security

- Passwords stored with a salted hash.
- Protected against SQL injection and script injection.
- Seats can never be oversold.

---

## Tech Stack

- *Backend*: Java 17 (built-in HTTP server, JDBC)
- *Databases*: MySQL (users, events, reservations) and MongoDB (places, jobs)
- *Frontend*: HTML, CSS, JavaScript
- *Tools*: Maven, Docker Compose
- *Concepts*: Abstract classes, inheritance, polymorphism, interfaces, generics, Singleton, Factory, DAO, MVC

---

*Note:* This project was developed as part of the SEN6000 Advanced Programming module at Cardiff Metropolitan University.
