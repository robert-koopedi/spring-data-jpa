// server.js
const express = require("express");
const cors = require("cors");
const db = require("./db");

const app = express();
app.use(cors());
app.use(express.json());

// Get employees
app.get("/employees", (req, res) => {
  db.query("SELECT * FROM employee", (err, results) => {
    if (err) return res.status(500).json({ error: err.message });
    res.json(results);
  });
});

// Add employee
app.post("/employees", (req, res) => {
  const { first_name, last_name, email, age } = req.body;
  db.query(
    "INSERT INTO employee (first_name, last_name, email, age) VALUES (?, ?, ?, ?)",
    [first_name, last_name, email, age],
    (err, result) => {
      if (err) return res.status(500).json({ error: err.message });
      res.json({ id: result.insertId, first_name, last_name, email, age });
    }
  );
});

// Delete
app.delete("/employees/:id", (req, res) => {
  const { id } = req.params;
  db.query("DELETE FROM employee WHERE id = ?", [id], (err) => {
    if (err) return res.status(500).json({ error: err.message });
    res.json({ message: "Deleted successfully" });
  });
});

app.listen(5000, () => console.log("Server running on port 5000"));
