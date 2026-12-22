# Events App

A full-stack event booking app. Users can view events, add events, search, and book tickets. The system prevents overbooking using a database transaction.

## Tech stack

- **Frontend:** HTML, CSS, JavaScript (no framework)
- **Backend:** Node.js 24, Express 5
- **Database:** PostgreSQL 17
- **Infrastructure:** Docker Compose (app + db), Nginx, Ubuntu VPS

## API

| Method | Path | Description |
| --- | --- | --- |
| GET | `/api/events` | List all events |
| GET | `/api/events?q=word` | Search by title, location or description |
| GET | `/api/events/:id` | Get one event |
| POST | `/api/events` | Add an event |
| POST | `/api/events/:id/bookings` | Book tickets (409 if not enough seats) |
| GET | `/api/health` | Health check |

## Run locally

1. Create a `.env` file:
   ```
   DB_PASSWORD=your_password
   DATABASE_URL=postgres://huda:your_password@localhost:5432/events
   PORT=3000
   ```
2. Start everything:
   ```bash
   docker compose up -d --build
   ```
3. Open http://localhost:3000