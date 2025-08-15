import React from "react";
import CrudTable from "./components/CrudTable";

function App() {
  return (
    <div className="App">
      <CrudTable
        title="Employees"
        apiEndpoint="http://localhost:5000/employees"
        columns={[
          { label: "Name", accessor: "name" },
          { label: "Position", accessor: "position" },
        ]}
      />

      <CrudTable
        title="Items"
        apiEndpoint="http://localhost:5000/items"
        columns={[
          { label: "Name", accessor: "name" },
          { label: "Quantity", accessor: "quantity" },
        ]}
      />

      <CrudTable
        title="Students"
        apiEndpoint="http://localhost:5000/students"
        columns={[
          { label: "Name", accessor: "name" },
          { label: "Grade", accessor: "grade" },
        ]}
      />
    </div>
  );
}

export default App;
