import React, { useEffect, useState } from "react";
import "../index.css";

const CrudTable = ({ title, apiEndpoint, columns }) => {
  const safeColumns = columns || [];
  const [items, setItems] = useState([]);
  const [formData, setFormData] = useState({});

  // Fetch data from backend when component mounts
  useEffect(() => {
    fetch(apiEndpoint)
      .then((res) => res.json())
      .then((data) => setItems(data))
      .catch((err) => console.error("Error fetching data:", err));
  }, [apiEndpoint]);

  // Handle input change
  const handleChange = (e, field) => {
    setFormData({
      ...formData,
      [field]: e.target.value,
    });
  };

  // Add new row (locally; can extend to backend POST later)
  const handleAdd = () => {
    if (safeColumns.some((col) => !formData[col.accessor])) {
      alert("Please fill in all fields.");
      return;
    }
    setItems([...items, { ...formData, id: Date.now() }]);
    setFormData({});
  };

  // Delete row (locally; can extend to backend DELETE later)
  const handleDelete = (id) => {
    setItems(items.filter((item) => item.id !== id));
  };

  return (
    <div className="crud-container">
      <h2 className="crud-title">{title}</h2>

      <table className="crud-table">
        <thead>
          <tr>
            {safeColumns.map((col) => (
              <th key={col.accessor}>{col.label}</th>
            ))}
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {items.length > 0 ? (
            items.map((item) => (
              <tr key={item.id || item.emp_id}>
                {safeColumns.map((col) => (
                  <td key={col.accessor}>{item[col.accessor]}</td>
                ))}
                <td>
                  <button
                    className="delete-btn"
                    onClick={() => handleDelete(item.id || item.emp_id)}
                  >
                    Delete
                  </button>
                </td>
              </tr>
            ))
          ) : (
            <tr>
              <td colSpan={safeColumns.length + 1} className="no-data">
                No records found
              </td>
            </tr>
          )}
        </tbody>
      </table>

      {/* Add new row form */}
      <div className="crud-form">
        {safeColumns.map((col) => (
          <input
            key={col.accessor}
            type="text"
            placeholder={col.label}
            value={formData[col.accessor] || ""}
            onChange={(e) => handleChange(e, col.accessor)}
          />
        ))}
        <button className="add-btn" onClick={handleAdd}>
          Add
        </button>
      </div>
    </div>
  );
};

export default CrudTable;
