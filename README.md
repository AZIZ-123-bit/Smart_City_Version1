# SmartCity - Version 1 (first submission)

SEN6000 Advanced Programming - Cardiff Metropolitan University
Student: Mohamed Aziz Ben Salah

A smart city guide for visitors, students, tourists and sport fans.
This is the first version: the core of the project is finished and the extra modules come next.
Progress: about 55% of the planned work.

## 1. Technologies

| Part | Technology |
|------|-----------|
| Back end | Java 17, built-in HTTP server, JDBC |
| SQL database | MySQL 8 (users, events, reservations) |
| NoSQL database | MongoDB (places, jobs) |
| Front end | HTML, CSS, JavaScript |
| Build | Maven, Docker |

## 2. Run with Docker

1. Install and start Docker Desktop.
2. Open a terminal in this folder.
3. Run: `docker compose up --build`
4. Open http://localhost:8080

To stop: `docker compose down`
To reset the databases: `docker compose down -v`

## 3. Run without Docker

1. Install Java 17, Maven, MySQL and MongoDB, then start both databases.
2. Edit `config.properties` if your MySQL password is not empty.
3. Run: `mvn compile exec:java`
4. Open http://localhost:8080

## 4. Demo accounts

| Role | E-mail | Password |
|------|--------|----------|
| Administrator | admin@city.com | admin123 |
| User | user@city.com | user123 |

## 5. Work plan (in the order of development)

| Step | Feature | Page and script | Status |
|------|---------|-----------------|--------|
| 1 | Databases and project setup | Database.java, Dockerfile | Done |
| 2 | Accounts: register, sign in, roles | login.html, login.js | Done |
| 3 | Home page and Cardiff layout | index.html, home.js, api.js | Done |
| 4 | Administration | admin.html, admin.js | Done (basic) |
| 5 | Tourism: hotels, restaurants, attractions | tourism.html, tourism.js | Done |
| 6 | Student: universities, schools, libraries | student.html, student.js | Done |
| 7 | Sport events and ticket reservation | sport.html, sport.js | Done |
| 8 | My tickets (see and cancel) | mytickets.html, mytickets.js | Done |
| 9 | Jobs | jobs.html, jobs.js | Done |
| 10 | Business centres and industries | business.html, business.js | Done |
| 11 | Tourism extras: theatres, ATMs, shops | tourism.js | Next |
| 12 | Student extras: colleges, coaching centres | student.js | Next |
| 13 | City services: rental, transport, healthcare, emergency | services.html | Next |
| 14 | Flights reservation | flights.html | Next |
| 15 | Business news | business.js | Next |
| 16 | City map | map.html | Next |
| 17 | Extra options: dark mode, city assistant | later | Next |

Steps 1 to 10 are finished. Steps 11 to 17 are planned for the final version.

## 6. Scripts

| Script | Job |
|--------|-----|
| icons.js | small line icons |
| api.js | shared functions: call the server, sidebar, top bar, footer |
| places.js | shared code to list, search and delete places |
| home.js | home page |
| login.js | sign in and create account |
| tourism.js, student.js, business.js | choose which place types a page shows |
| sport.js | sport events and reservation |
| mytickets.js | list and cancel reservations |
| jobs.js | job list |
| admin.js | add content and manage users |

## 7. Databases

SQL (MySQL):
- `users` - accounts with salted, hashed passwords
- `events` - sport events with capacity and reserved seats
- `reservations` - tickets of a user for an event (foreign keys)
- A booking is one transaction, so two users can never take the same last seat.

NoSQL (MongoDB, database `smartcity_app`):
- `places` - hotels, restaurants, attractions, universities, schools, libraries, businesses
- `jobs` - job openings

## 8. Folder structure

```
src/main/java/smartcity
  Main.java         start of the program
  Config.java       reads settings
  model/            classes (Place, Hotel, SportEvent, User ...)
  dao/              database access (UserDao, EventDao, PlaceDao ...)
  controller/       web routes (login, places, events, jobs, admin)
web/                pages, css and javascript
Dockerfile, docker-compose.yml, pom.xml, config.properties
```

## 9. Object-oriented concepts used

- Abstraction and inheritance: abstract `Place` with children `Hotel`, `Restaurant`, `Attraction`, `University`, `School`, `Library`, `Business`
- Polymorphism: each place gives its own `describe()`
- Interfaces: `Searchable`, `Bookable`
- Generics: `Search.filter(List<T extends Searchable>, text)`
- Custom exception: `NoSeatsException`
- Encapsulation: private fields with getters in `User`

## 10. Design patterns

| Pattern | Where |
|---------|-------|
| Singleton | `Database.getInstance()` |
| Factory | `PlaceFactory` creates the right place class |
| DAO | `UserDao`, `EventDao`, `PlaceDao`, `JobDao`, `ReservationDao` |
| MVC | model classes, controllers and HTML pages |

## 11. Security

- Prepared statements (no SQL injection)
- All text is escaped in the pages (no XSS)
- Only the administrator can add or delete content
- Passwords are salted and hashed
