
const API_URL = "/api/loan-applications";

let editingApplicationId = null;

// Load all applications
async function loadApplications() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const applications = await response.json();
        const tbody = document.getElementById("applicationTableBody");

        tbody.innerHTML = "";

        applications.forEach(app => {
            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${app.applicationId ?? ""}</td>
                <td>${app.applicationNumber ?? ""}</td>
                <td>${app.customerName ?? app.customerId ?? ""}</td>
                <td>${app.branchName ?? app.branchId ?? ""}</td>
                <td>${app.requestedAmount ?? ""}</td>
                <td>${app.loanPurpose ?? ""}</td>
                <td>${app.requestedTenureMonths ?? ""} Months</td>
                <td>${app.applicationStatus ?? ""}</td>
                <td>
                    <button type="button" onclick="editApplication(${app.applicationId})">
                        Edit
                    </button>
                    <button type="button" onclick="deleteApplication(${app.applicationId})">
                        Delete
                    </button>
                </td>
            `;

            tbody.appendChild(row);
        });

    } catch (error) {
        console.error(error);
        alert("Unable to load applications: " + error.message);
    }
}


// Create and Update Application
async function saveApplication(event) {
    event.preventDefault();

    const employeeValue =
        document.getElementById("assignedEmployeeId").value.trim();

    const application = {
        customerId: Number(document.getElementById("customerId").value),
        branchId: Number(document.getElementById("branchId").value),

        assignedEmployeeId: employeeValue
            ? Number(employeeValue)
            : null,

        policyId: Number(document.getElementById("creditPolicyId").value),

        applicationNumber:
            document.getElementById("applicationNumber").value.trim(),

        applicationDate:
            document.getElementById("applicationDate").value,

        requestedAmount:
            Number(document.getElementById("requestedAmount").value),

        loanPurpose:
            document.getElementById("loanPurpose").value.trim(),

        requestedTenureMonths:
            Number(document.getElementById("requestedTenureMonths").value),

        applicationStatus:
            document.getElementById("applicationStatus").value,

        remarks:
            document.getElementById("remarks").value.trim()
    };

    try {
        const isEditing = editingApplicationId !== null;

        const url = isEditing
            ? `${API_URL}/${editingApplicationId}`
            : API_URL;

        const response = await fetch(url, {
            method: isEditing ? "PUT" : "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(application)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert(isEditing
            ? "Application updated successfully!"
            : "Application submitted successfully!");

        resetForm();
        await loadApplications();

    } catch (error) {
        console.error(error);
        alert("Operation failed: " + error.message);
    }
}


// Edit Application
async function editApplication(id) {
    try {
        const response = await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const app = await response.json();

        editingApplicationId = id;

        document.getElementById("customerId").value =
            app.customerId ?? "";

        document.getElementById("branchId").value =
            app.branchId ?? "";

        document.getElementById("assignedEmployeeId").value =
            app.assignedEmployeeId ?? "";

        document.getElementById("creditPolicyId").value =
            app.policyId ?? app.creditPolicyId ?? "";

        document.getElementById("applicationNumber").value =
            app.applicationNumber ?? "";

        document.getElementById("applicationDate").value =
            app.applicationDate ?? "";

        document.getElementById("requestedAmount").value =
            app.requestedAmount ?? "";

        document.getElementById("loanPurpose").value =
            app.loanPurpose ?? "";

        document.getElementById("requestedTenureMonths").value =
            app.requestedTenureMonths ?? "";

        document.getElementById("applicationStatus").value =
            app.applicationStatus ?? "";

        document.getElementById("remarks").value =
            app.remarks ?? "";

        document.querySelector("#applicationForm button[type='submit']")
            .textContent = "Update Application";

        document.getElementById("cancelEdit").style.display = "inline-block";

        document.getElementById("applicationForm")
            .scrollIntoView({ behavior: "smooth" });

    } catch (error) {
        console.error(error);
        alert("Unable to edit application: " + error.message);
    }
}


// Delete Application
async function deleteApplication(id) {
    const confirmed = confirm(
        "Are you sure you want to delete this application?"
    );

    if (!confirmed) return;

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Application deleted successfully!");

        await loadApplications();

    } catch (error) {
        console.error(error);
        alert("Unable to delete application: " + error.message);
    }
}


// Reset Form
function resetForm() {
    document.getElementById("applicationForm").reset();

    editingApplicationId = null;

    document.querySelector("#applicationForm button[type='submit']")
        .textContent = "Submit Application";

    document.getElementById("cancelEdit").style.display = "none";
}


// Initialize Page
document.addEventListener("DOMContentLoaded", () => {

    document.getElementById("applicationForm")
        .addEventListener("submit", saveApplication);

    document.getElementById("refreshApplications")
        .addEventListener("click", loadApplications);

    document.getElementById("cancelEdit")
        .addEventListener("click", resetForm);

    loadApplications();
});
