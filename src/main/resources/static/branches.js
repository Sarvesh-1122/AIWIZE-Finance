
const API_URL = "/api/branches";

async function loadBranches() {
    const tableBody = document.getElementById("branchTableBody");

    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch branches");
        }

        const branches = await response.json();
        tableBody.innerHTML = "";

        branches.forEach(branch => {
            const row = document.createElement("tr");

            [
                branch.branchId,
                branch.branchName,
                branch.branchCode,
                branch.ifscCode,
                branch.city,
                branch.phone
            ].forEach(value => {
                const cell = document.createElement("td");
                cell.textContent = value ?? "";
                row.appendChild(cell);
            });

            tableBody.appendChild(row);
        });

    } catch (error) {
        console.error(error);
        document.getElementById("message").textContent =
            "Error loading branches. Check backend.";
    }
}

document.getElementById("branchForm").addEventListener("submit", async function(event) {
    event.preventDefault();

    const branchData = {
        branchName: document.getElementById("branchName").value,
        branchCode: document.getElementById("branchCode").value,
        ifscCode: document.getElementById("ifscCode").value,
        phone: document.getElementById("phone").value,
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
            body: JSON.stringify(branchData)
        });

        if (!response.ok) {
            const error = await response.json();
            throw new Error(error.message || JSON.stringify(error));
        }

        document.getElementById("message").textContent =
            "Branch added successfully!";

        this.reset();
        loadBranches();

    } catch (error) {
        document.getElementById("message").textContent =
            "Error: " + error.message;
    }
});

loadBranches();
