
const API_URL = "/api/customers";

// Load all customers
async function loadCustomers() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch customers");
        }

        const customers = await response.json();

        const table = document.getElementById("customerTable");
        table.innerHTML = "";

        customers.forEach(customer => {
            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${customer.customerId}</td>
                <td>${customer.fullName}</td>
                <td>${customer.email}</td>
                <td>${customer.phone}</td>
            `;

            table.appendChild(row);
        });

    } catch (error) {
        console.error(error);
        document.getElementById("message").textContent =
            "Unable to load customers.";
    }
}

// Add new customer
document.getElementById("customerForm")
    .addEventListener("submit", async function(event) {

    event.preventDefault();

    const customer = {
        fullName: document.getElementById("fullName").value,
        email: document.getElementById("email").value,
        phone: document.getElementById("phone").value,
        dateOfBirth: document.getElementById("dateOfBirth").value,
        gender: document.getElementById("gender").value,
        panNumber: document.getElementById("panNumber").value,
        branchId: Number(document.getElementById("branchId").value),
        address: document.getElementById("address").value,
        city: document.getElementById("city").value,
        state: document.getElementById("state").value,
        pincode: document.getElementById("pincode").value
    };

    try {
        const response = await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(customer)
        });

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || "Customer could not be saved");
        }

        document.getElementById("message").textContent =
            "Customer added successfully!";

        document.getElementById("customerForm").reset();

        loadCustomers();

    } catch (error) {
        console.error(error);
        document.getElementById("message").textContent =
            "Error: " + error.message;
    }
});

// Load customers when page opens
loadCustomers();
