const express = require('express');
const app = express();
const port = 3000;

app.use(express.json());
let dataStore = [];

app.get('/api/data', (req, res) => {
  res.json({ message: 'Hello from API', data: dataStore });
});

app.post('/api/data', (req, res) => {
  const { name } = req.body || {};
  if (!name) return res.status(400).json({ error: 'Name is required' });
  dataStore.push(name);
  res.json({ message: `Data received: ${name}` });
});

app.listen(port, () => console.log(`Server running at http://localhost:${port}`));
