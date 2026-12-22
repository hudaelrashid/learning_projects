// ═══ 1. Grab the elements we need from the HTML ═══
const eventsEl = document.querySelector('#events');
const messageEl = document.querySelector('#message');
const addDialog = document.querySelector('#addDialog');
const bookDialog = document.querySelector('#bookDialog');
const addForm = document.querySelector('#addForm');
const bookForm = document.querySelector('#bookForm');
let selectedEventId = null; // which event the user is booking

// ═══ 2. Helpers ═══

// Show a green (ok) or red (error) message for 4 seconds
function showMessage(text, type = 'ok') {
  messageEl.textContent = text;
  messageEl.className = `message ${type}`;
  messageEl.hidden = false;
  setTimeout(() => (messageEl.hidden = true), 4000);
}

// Call our backend API, and throw an error if it fails
async function api(path, options = {}) {
  const res = await fetch(path, {
    headers: { 'Content-Type': 'application/json' },
    ...options,
  });
  const data = await res.json();
  if (!res.ok) throw new Error(data.error || 'Something went wrong');
  return data;
}

// ═══ 3. Build one event card ═══
function eventCard(ev) {
  const left = ev.capacity - ev.seats_booked;
  const date = new Date(ev.starts_at).toLocaleString('en-GB', {
    dateStyle: 'medium',
    timeStyle: 'short',
  });

  const card = document.createElement('article');
  card.className = 'card';
  card.innerHTML = `
    <h3></h3>
    <p class="meta"></p>
    <p class="desc"></p>
    <div class="footer">
      <span class="seats"></span>
      <button class="btn"></button>
    </div>`;

  // Fill the text with textContent (safe: user text can't inject HTML)
  card.querySelector('h3').textContent = ev.title;
  card.querySelector('.meta').textContent =
    `${ev.location} · ${date} · ${Number(ev.price) === 0 ? 'Free' : ev.price}`;
  card.querySelector('.desc').textContent = ev.description || '';
  card.querySelector('.seats').textContent = `${left} of ${ev.capacity} seats left`;

  const btn = card.querySelector('button');
  btn.textContent = left > 0 ? 'Book' : 'Sold out';
  btn.disabled = left <= 0;
  btn.addEventListener('click', () => openBooking(ev));

  return card;
}

// ═══ 4. Load events from the API and show them ═══
async function loadEvents(q = '') {
  try {
    const events = await api(`/api/events?q=${encodeURIComponent(q)}`);
    eventsEl.replaceChildren(...events.map(eventCard));
    if (events.length === 0) eventsEl.textContent = 'No events found.';
  } catch (err) {
    showMessage(err.message, 'error');
  }
}

// ═══ 5. Search ═══
document.querySelector('#searchForm').addEventListener('submit', (e) => {
  e.preventDefault();
  loadEvents(document.querySelector('#q').value);
});

// ═══ 6. Add an event ═══
document.querySelector('#openAdd').addEventListener('click', () => addDialog.showModal());

addForm.addEventListener('submit', async (e) => {
  e.preventDefault();
  const data = Object.fromEntries(new FormData(addForm));
  data.starts_at = new Date(data.starts_at).toISOString();
  try {
    await api('/api/events', { method: 'POST', body: JSON.stringify(data) });
    addDialog.close();
    addForm.reset();
    showMessage('Event added');
    loadEvents();
  } catch (err) {
    showMessage(err.message, 'error');
  }
});

// ═══ 7. Book tickets ═══
function openBooking(ev) {
  selectedEventId = ev.id;
  document.querySelector('#bookTitle').textContent = `Book: ${ev.title}`;
  bookDialog.showModal();
}

bookForm.addEventListener('submit', async (e) => {
  e.preventDefault();
  const data = Object.fromEntries(new FormData(bookForm));
  try {
    await api(`/api/events/${selectedEventId}/bookings`, {
      method: 'POST',
      body: JSON.stringify(data),
    });
    bookDialog.close();
    bookForm.reset();
    showMessage('Booking confirmed');
    loadEvents();
  } catch (err) {
    showMessage(err.message, 'error');
  }
});

// ═══ 8. Every "Cancel" button closes its popup ═══
document.querySelectorAll('[data-close]').forEach((b) =>
  b.addEventListener('click', () => b.closest('dialog').close())
);

// ═══ 9. Start: load the events when the page opens ═══
loadEvents();