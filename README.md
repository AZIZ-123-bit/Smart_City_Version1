# SmartCity

A web guide to a smart city for visitors, students, tourists and sport fans.

**Module:** SEN6000 Advanced Programming, Cardiff Metropolitan University
**Student:** Mohamed Aziz Ben Salah
**Status:** Version 1, first submission (about 55% of the planned work)

## Features

Finished in this version:

1. Home page, sign in and create account
2. Tourism: hotels, restaurants, attractions
3. Student: universities, schools, libraries
4. Sport events: reserve 1 to 6 tickets and cancel them in "My tickets"
5. Jobs: search job openings
6. Business: business centres and industries
7. Administration: add or delete places, events and jobs, and manage users

Planned for the final version: theatres, ATMs and shops, city services, flights, business news and a city map.

## Technologies

| Part | Technology |
|------|-----------|
| Back end | Java 17 |
| SQL database | MySQL (users, events, reservations) |
| NoSQL database | MongoDB (places, jobs) |
| Front end | HTML, CSS, JavaScript |
| Tools | Maven, Docker |

## How to run

You only need Docker Desktop.

1. Open a terminal in this folder.
2. Run `docker compose up --build`
3. Open http://localhost:8082

To stop the application, run `docker compose down`.
To reset the databases, run `docker compose down -v`.

## Demo accounts

| Role | E-mail | Password |
|------|--------|----------|
| Administrator | admin@city.com | admin123 |
| User | user@city.com | user123 |

## Project structure

```
src/main/java/smartcity
    model/        classes: Place, Hotel, SportEvent, User ...
    dao/          database access: PlaceDao, EventDao, UserDao ...
    controller/   web routes: login, places, events, jobs, admin
web/              pages, styles and scripts
```

## Object-oriented design

- **Inheritance and polymorphism:** abstract class `Place` with children `Hotel`, `Restaurant`, `Attraction`, `University`, `School`, `Library` and `Business`
- **Interfaces:** `Searchable` and `Bookable`
- **Generics:** `Search.filter(List<T extends Searchable>, text)`
- **Custom exception:** `NoSeatsException`

## Design patterns

| Pattern | Where |
|---------|-------|
| Singleton | `Database.getInstance()` |
| Factory | `PlaceFactory` |
| DAO | `UserDao`, `EventDao`, `PlaceDao`, `JobDao`, `ReservationDao` |
| MVC | model classes, controllers and HTML pages |

## Security

Prepared statements, escaped output, hashed passwords with salt, and administrator-only changes.
