import pg from 'pg';

// A "pool" = a group of ready connections to the database.
// Opening a new connection for every request is slow,
// so the pool keeps a few open and reuses them.
export const pool = new pg.Pool({
  connectionString: process.env.DATABASE_URL,
});