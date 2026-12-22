import express from 'express';
import eventsRouter from './routes/events.js';

const app = express();

app.use(express.json());            // read JSON sent by the browser
app.use(express.static('public'));  // serve the frontend files (tomorrow)

// A simple check that the server is alive
app.get('/api/health', (req, res) => res.json({ ok: true }));

// All event routes live under /api/events
app.use('/api/events', eventsRouter);

// If any route throws an error, Express 5 sends it here
app.use((err, req, res, next) => {
  console.error(err);
  res.status(500).json({ error: 'Server error' });
});

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => console.log(`Server running on http://localhost:${PORT}`));