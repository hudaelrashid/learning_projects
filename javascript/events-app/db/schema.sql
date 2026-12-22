-- Table 1: the events
CREATE TABLE IF NOT EXISTS events (
  id           SERIAL PRIMARY KEY,
  title        VARCHAR(200) NOT NULL,
  description  TEXT,
  location     VARCHAR(200) NOT NULL,
  starts_at    TIMESTAMPTZ  NOT NULL,
  price        NUMERIC(10,2) NOT NULL DEFAULT 0,
  capacity     INT NOT NULL CHECK (capacity > 0),
  seats_booked INT NOT NULL DEFAULT 0 CHECK (seats_booked >= 0),
  created_at   TIMESTAMPTZ NOT NULL DEFAULT now(),
  CHECK (seats_booked <= capacity)
);

-- Table 2: the bookings
CREATE TABLE IF NOT EXISTS bookings (
  id             SERIAL PRIMARY KEY,
  event_id       INT NOT NULL REFERENCES events(id) ON DELETE CASCADE,
  customer_name  VARCHAR(120) NOT NULL,
  customer_email VARCHAR(200) NOT NULL,
  tickets        INT NOT NULL CHECK (tickets BETWEEN 1 AND 10),
  created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- Two sample events so the page is not empty
INSERT INTO events (title, description, location, starts_at, price, capacity) VALUES
 ('Fintech Meetup', 'Talks on digital wallets', 'Cairo', '2027-01-20 18:00+02', 0, 50),
 ('JavaScript Workshop', 'Hands-on Node.js', 'Online', '2027-02-05 19:00+02', 10, 30);