import { Router } from 'express';
import { pool } from '../db.js';

const router = Router();

// Helper: turn the id from the URL into a valid number, or null
function parseId(value) {
  const id = Number(value);
  return Number.isInteger(id) && id > 0 ? id : null;
}

// ─────────────────────────────────────────────
// 1) GET /api/events            → all events
//    GET /api/events?q=cairo    → search
// ─────────────────────────────────────────────
router.get('/', async (req, res) => {
  const q = (req.query.q || '').trim();

  if (q) {
    const { rows } = await pool.query(
      `SELECT * FROM events
       WHERE title ILIKE $1 OR location ILIKE $1 OR description ILIKE $1
       ORDER BY starts_at`,
      [`%${q}%`]
    );
    return res.json(rows);
  }

  const { rows } = await pool.query('SELECT * FROM events ORDER BY starts_at');
  res.json(rows);
});

// ─────────────────────────────────────────────
// 2) GET /api/events/:id   → one event
// ─────────────────────────────────────────────
router.get('/:id', async (req, res) => {
  const id = parseId(req.params.id);
  if (!id) return res.status(400).json({ error: 'Invalid id' });

  const { rows } = await pool.query('SELECT * FROM events WHERE id = $1', [id]);
  if (rows.length === 0) return res.status(404).json({ error: 'Event not found' });

  res.json(rows[0]);
});

// ─────────────────────────────────────────────
// 3) POST /api/events   → add a new event
// ─────────────────────────────────────────────
router.post('/', async (req, res) => {
  const { title, description = '', location, starts_at, price = 0, capacity } = req.body;

  if (!title || !location || !starts_at || !(Number(capacity) > 0)) {
    return res.status(400).json({ error: 'title, location, starts_at and capacity are required' });
  }

  const { rows } = await pool.query(
    `INSERT INTO events (title, description, location, starts_at, price, capacity)
     VALUES ($1, $2, $3, $4, $5, $6)
     RETURNING *`,
    [title, description, location, starts_at, Number(price), Number(capacity)]
  );

  res.status(201).json(rows[0]);
});

// ─────────────────────────────────────────────
// 4) POST /api/events/:id/bookings   → book tickets
// ─────────────────────────────────────────────
router.post('/:id/bookings', async (req, res) => {
  const id = parseId(req.params.id);
  const { customer_name, customer_email } = req.body;
  const tickets = Number(req.body.tickets);

  if (!id || !customer_name || !customer_email || !Number.isInteger(tickets) || tickets < 1 || tickets > 10) {
    return res.status(400).json({ error: 'Name, email and 1-10 tickets are required' });
  }

  const client = await pool.connect();
  try {
    await client.query('BEGIN');

    // Reserve the seats ONLY if enough are left — in one statement
    const updated = await client.query(
      `UPDATE events SET seats_booked = seats_booked + $1
       WHERE id = $2 AND seats_booked + $1 <= capacity
       RETURNING id`,
      [tickets, id]
    );

    if (updated.rowCount === 0) {
      await client.query('ROLLBACK');
      return res.status(409).json({ error: 'Not enough seats left (or event not found)' });
    }

    const { rows } = await client.query(
      `INSERT INTO bookings (event_id, customer_name, customer_email, tickets)
       VALUES ($1, $2, $3, $4)
       RETURNING *`,
      [id, customer_name, customer_email, tickets]
    );

    await client.query('COMMIT');
    res.status(201).json(rows[0]);
  } catch (err) {
    await client.query('ROLLBACK');
    throw err;
  } finally {
    client.release();
  }
});

export default router;