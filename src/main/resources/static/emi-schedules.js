
const API_URL = "/api/emi-schedules";

let editingEmiId = null;

// Load all EMI schedules
async function loadEmiSchedules() {
    const tbody = document.getElementById("emiTableBody");

    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const schedules = await response.json();

        tbody.innerHTML = "";

        schedules.forEach(emi => {
            const row = document.createElement("tr");

            // IMPORTANT: API response uses emiId, not emiScheduleId
            const values = [
                emi.emiId,
                emi.loanId,
                emi.installmentNumber,
                emi.dueDate,
                emi.principalAmount,
                emi.interestAmount,
                emi.emiAmount,
                emi.paidAmount,
                emi.paymentDate,
                emi.paymentStatus
            ];

            values.forEach(value => {
                const td = document.createElement("td");
                td.textContent = value ?? "";
                row.appendChild(td);
            });

            // Action buttons
            const actionCell = document.createElement("td");

            const editButton = document.createElement("button");
            editButton.type = "button";
            editButton.textContent = "Edit";
            editButton.onclick = () => editEmi(emi);

            const deleteButton = document.createElement("button");
            deleteButton.type = "button";
            deleteButton.textContent = "Delete";
            deleteButton.onclick = () => deleteEmi(emi.emiId);

            actionCell.append(editButton, deleteButton);
            row.appendChild(actionCell);

            tbody.appendChild(row);
        });

    } catch (error) {
        console.error("Load EMI error:", error);
        alert("Unable to load EMI schedules: " + error.message);
    }
}


// Add or Update EMI Schedule
async function saveEmi(event) {
    event.preventDefault();

    const emi = {
        loanId: Number(document.getElementById("loanId").value),

        installmentNumber: Number(
            document.getElementById("installmentNumber").value
        ),

        dueDate: document.getElementById("dueDate").value,

        principalAmount: Number(
            document.getElementById("principalAmount").value
        ),

        interestAmount: Number(
            document.getElementById("interestAmount").value
        ),

        emiAmount: Number(
            document.getElementById("emiAmount").value
        ),

        paidAmount: Number(
            document.getElementById("paidAmount").value
        ),

        paymentDate:
            document.getElementById("paymentDate").value || null,

        paymentStatus:
            document.getElementById("paymentStatus").value
    };

    try {
        const url = editingEmiId
            ? `${API_URL}/${editingEmiId}`
            : API_URL;

        const response = await fetch(url, {
            method: editingEmiId ? "PUT" : "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(emi)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert(
            editingEmiId
                ? "EMI Schedule updated successfully!"
                : "EMI Schedule added successfully!"
        );

        resetEmiForm();
        loadEmiSchedules();

    } catch (error) {
        console.error("Save EMI error:", error);
        alert("EMI Schedule not saved: " + error.message);
    }
}


// Edit EMI Schedule
function editEmi(emi) {

    // IMPORTANT: Use emiId
    editingEmiId = emi.emiId;

    document.getElementById("loanId").value =
        emi.loanId ?? "";

    document.getElementById("installmentNumber").value =
        emi.installmentNumber ?? "";

    document.getElementById("dueDate").value =
        emi.dueDate ?? "";

    document.getElementById("principalAmount").value =
        emi.principalAmount ?? "";

    document.getElementById("interestAmount").value =
        emi.interestAmount ?? "";

    document.getElementById("emiAmount").value =
        emi.emiAmount ?? "";

    document.getElementById("paidAmount").value =
        emi.paidAmount ?? "";

    document.getElementById("paymentDate").value =
        emi.paymentDate ?? "";

    document.getElementById("paymentStatus").value =
        emi.paymentStatus ?? "";

    document.getElementById("formHeading").textContent =
        "Update EMI Schedule";

    document.getElementById("submitButton").textContent =
        "Update EMI";

    document.getElementById("cancelEdit").style.display =
        "inline-block";

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });
}


// Delete EMI Schedule
async function deleteEmi(emiId) {

    if (!confirm("Are you sure you want to delete this EMI schedule?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${emiId}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("EMI Schedule deleted successfully!");

        loadEmiSchedules();

    } catch (error) {
        console.error("Delete EMI error:", error);
        alert("EMI Schedule not deleted: " + error.message);
    }
}


// Reset EMI Form
function resetEmiForm() {

    document.getElementById("emiForm").reset();

    editingEmiId = null;

    document.getElementById("formHeading").textContent =
        "Add New EMI Schedule";

    document.getElementById("submitButton").textContent =
        "Add EMI Schedule";

    document.getElementById("cancelEdit").style.display =
        "none";
}


// Page Initialization
document.addEventListener("DOMContentLoaded", () => {

    document.getElementById("emiForm")
        .addEventListener("submit", saveEmi);

    document.getElementById("refreshEmi")
        .addEventListener("click", loadEmiSchedules);

    document.getElementById("cancelEdit")
        .addEventListener("click", resetEmiForm);

    loadEmiSchedules();
});
