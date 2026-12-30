
const API_URL = "/api/loans";

let editingLoanId = null;

async function loadLoans() {
    const tbody = document.getElementById("loanTableBody");

    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const loans = await response.json();
        tbody.innerHTML = "";

        loans.forEach(loan => {
            const row = document.createElement("tr");

            const values = [
                loan.loanId,
                loan.loanAccountNumber,
                loan.applicationId,
                loan.customerId,
                loan.principalAmount,
                loan.interestRate,
                loan.monthlyEmi,
                loan.outstandingAmount,
                loan.tenureMonths,
                loan.loanStatus
            ];

            values.forEach(value => {
                const td = document.createElement("td");
                td.textContent = value ?? "";
                row.appendChild(td);
            });

            const actionCell = document.createElement("td");

            const editButton = document.createElement("button");
            editButton.textContent = "Edit";
            editButton.type = "button";
            editButton.onclick = () => editLoan(loan);

            const deleteButton = document.createElement("button");
            deleteButton.textContent = "Delete";
            deleteButton.type = "button";
            deleteButton.onclick = () => deleteLoan(loan.loanId);

            actionCell.append(editButton, deleteButton);
            row.appendChild(actionCell);

            tbody.appendChild(row);
        });

    } catch (error) {
        console.error("Load loans error:", error);
        alert("Unable to load loans: " + error.message);
    }
}

async function addOrUpdateLoan(event) {
    event.preventDefault();

    const loan = {
        applicationId: Number(document.getElementById("applicationId").value),
        customerId: Number(document.getElementById("customerId").value),
        branchId: Number(document.getElementById("branchId").value),
        loanAccountNumber: document.getElementById("loanAccountNumber").value.trim(),
        principalAmount: Number(document.getElementById("principalAmount").value),
        interestRate: Number(document.getElementById("interestRate").value),
        tenureMonths: Number(document.getElementById("tenureMonths").value),
        monthlyEmi: Number(document.getElementById("monthlyEmi").value),
        outstandingAmount: Number(document.getElementById("outstandingAmount").value),
        disbursementDate: document.getElementById("disbursementDate").value,
        loanStatus: document.getElementById("loanStatus").value
    };

    try {
        const url = editingLoanId
            ? `${API_URL}/${editingLoanId}`
            : API_URL;

        const response = await fetch(url, {
            method: editingLoanId ? "PUT" : "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(loan)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert(editingLoanId
            ? "Loan updated successfully!"
            : "Loan added successfully!");

        resetForm();
        loadLoans();

    } catch (error) {
        console.error("Save loan error:", error);
        alert("Loan not saved: " + error.message);
    }
}

function editLoan(loan) {
    editingLoanId = loan.loanId;

    document.getElementById("applicationId").value = loan.applicationId ?? "";
    document.getElementById("customerId").value = loan.customerId ?? "";
    document.getElementById("branchId").value = loan.branchId ?? "";
    document.getElementById("loanAccountNumber").value = loan.loanAccountNumber ?? "";
    document.getElementById("principalAmount").value = loan.principalAmount ?? "";
    document.getElementById("interestRate").value = loan.interestRate ?? "";
    document.getElementById("tenureMonths").value = loan.tenureMonths ?? "";
    document.getElementById("monthlyEmi").value = loan.monthlyEmi ?? "";
    document.getElementById("outstandingAmount").value = loan.outstandingAmount ?? "";
    document.getElementById("disbursementDate").value = loan.disbursementDate ?? "";
    document.getElementById("loanStatus").value = loan.loanStatus ?? "";

    document.getElementById("formHeading").textContent = "Update Loan";
    document.getElementById("submitButton").textContent = "Update Loan";
    document.getElementById("cancelEdit").style.display = "block";

    window.scrollTo({ top: 0, behavior: "smooth" });
}

async function deleteLoan(loanId) {
    if (!confirm("Are you sure you want to delete this loan?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${loanId}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Loan deleted successfully!");
        loadLoans();

    } catch (error) {
        console.error("Delete loan error:", error);
        alert("Loan not deleted: " + error.message);
    }
}

function resetForm() {
    document.getElementById("loanForm").reset();

    editingLoanId = null;

    document.getElementById("formHeading").textContent = "Add New Loan";
    document.getElementById("submitButton").textContent = "Add Loan";
    document.getElementById("cancelEdit").style.display = "none";
}

document.addEventListener("DOMContentLoaded", () => {
    document.getElementById("loanForm")
        .addEventListener("submit", addOrUpdateLoan);

    document.getElementById("refreshLoans")
        .addEventListener("click", loadLoans);

    document.getElementById("cancelEdit")
        .addEventListener("click", resetForm);

    loadLoans();
});
