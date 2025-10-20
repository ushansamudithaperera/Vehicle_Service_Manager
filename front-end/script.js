const API_BASE = "http://localhost:8080/api/vehicles";

document.getElementById("addForm").addEventListener("submit", async (e) => {
  e.preventDefault();

  const vehicle = {
    ownerName: document.getElementById("ownerName").value,
    serviceYear: parseInt(document.getElementById("serviceYear").value),
    vehicleType: document.getElementById("vehicleType").value,
  };

  const res = await fetch(API_BASE, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(vehicle),
  });

  if (res.ok) {
    alert("Vehicle added successfully!");
    e.target.reset(); 
  } else {
    alert("Error adding vehicle! Check API status.");
  }
});

async function getVehiclesByYear() {
  const year = document.getElementById("searchYear").value;
  if (!year) return; 

  const res = await fetch(`${API_BASE}/year/${year}`);
  const data = await res.json();

  const tbody = document.querySelector("#vehicleTable tbody");
  tbody.innerHTML = ""; 
  if (data.length === 0) {
    tbody.innerHTML = "<tr><td colspan='4'>No records found</td></tr>";
    return;
  }

  data.forEach(v => {
    const row = `<tr>
      <td>${v.serviceId}</td>
      <td>${v.ownerName}</td>
      <td>${v.serviceYear}</td>
      <td>${v.vehicleType}</td>
    </tr>`;
    tbody.innerHTML += row;
  });
}

async function getVehicleType() {
  const id = document.getElementById("serviceId").value;
  const result = document.getElementById("vehicleTypeResult");
  result.textContent = "Searching...";

  if (!id) {
    result.textContent = "Please enter a Service ID.";
    return;
  }
  
  const res = await fetch(`${API_BASE}/type/${id}`);
  
  if (res.ok) {
    const type = await res.text();
    result.textContent = `Vehicle Type: ${type}`;
  } else {
    result.textContent = "No record found for that ID.";
  }
}

async function deleteByYear() {
  const year = document.getElementById("deleteYear").value;
  const result = document.getElementById("deleteResult");
  
  if (!year) {
    result.textContent = "Please enter a Year to delete records.";
    return;
  }
  
  const confirmDelete = confirm(`Are you sure you want to delete ALL records for the year ${year}?`);
  if (!confirmDelete) return;

  const res = await fetch(`${API_BASE}/year/${year}`, { method: "DELETE" });

  if (res.ok) {
    const msg = await res.text();
    result.textContent = `${msg}`;
    getVehiclesByYear(); 
  } else {
    result.textContent = "Error deleting records.";
  }
}