# Shelfwise — Library Management System (Java Full Stack, futuristic UI)

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3, Spring Data JPA, REST API |
| Server pages | JSP + JSTL (`src/main/webapp/WEB-INF/jsp`) |
| Frontend SPA | React 18 (`src/main/resources/static/react`, loaded from CDN — no npm needed) |
| Styling / scripts | HTML, CSS (`static/css/style.css`), JavaScript (`static/js/app.js`) |
| Database | SQL (`schema.sql`, `data.sql`) — built-in H2 (MySQL mode) by default, MySQL optional |

## Features
- Dashboard with titles, members, issued and overdue counts, recent loans
- Books: add, live search, remove, copy tracking
- Members: add, search, remove
- Issue & return: 14-day loans, overdue status, fine of Rs 5 per late day
- React view (`/react/index.html`) using the REST API at `/api/*`

## Run in VS Code
1. Install **JDK 17+** (e.g. Temurin) and VS Code.
2. Open this folder in VS Code and install the recommended extensions (Extension Pack for Java, Spring Boot Extension Pack).
3. In the VS Code terminal run:
   - Windows: `mvnw.cmd spring-boot:run`
   - Mac/Linux: `./mvnw spring-boot:run`
   (You can also click **Run** above `main` in `LibraryApplication.java`.)
4. Open http://localhost:8080 (JSP pages) or http://localhost:8080/react/index.html (React view).

Data is saved in `./data/` and stays between runs. Database console: http://localhost:8080/h2-console
(JDBC URL `jdbc:h2:file:./data/library;MODE=MySQL;DATABASE_TO_LOWER=TRUE;AUTO_SERVER=TRUE`, user `sa`, no password).

## Using MySQL
Create a database named `library`, then follow the comments in `src/main/resources/application.properties`.
`schema.sql` creates the tables and `data.sql` adds sample rows automatically.

## API
| Method | URL | Purpose |
|---|---|---|
| GET | /api/stats | Dashboard counts |
| GET/POST | /api/books | List / add books |
| GET | /api/members | List members |
| GET/POST | /api/loans | List loans / issue `{bookId, memberId}` |
| POST | /api/loans/{id}/return | Return a book |
