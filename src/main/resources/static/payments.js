
const API_URL = "/api/payments";

let editingPaymentId = null;

// Load all payments
async function loadPayments() {
    const tbody = document.getElementById("paymentTableBody");

    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const payments = await response.json();

        tbody.innerHTML = "";

        payments.forEach(payment => {
            const row = document.createElement("tr");

            const values = [
                payment.paymentId,
                payment.loanId,
                payment.emiId,
                payment.transactionReference,
                payment.amount,
                payment.paymentMode,
                payment.paymentStatus,
                payment.paymentDate,
                payment.remarks
            ];

            values.forEach(value => {
                const td = document.createElement("td");
                td.textContent = value ?? "";
                row.appendChild(td);
            });

            const actionCell = document.createElement("td");

            const editButton = document.createElement("button");
            editButton.type = "button";
            editButton.textContent = "Edit";
            editButton.onclick = () => editPayment(payment);

            const deleteButton = document.createElement("button");
            deleteButton.type = "button";
            deleteButton.textContent = "Delete";
            deleteButton.onclick = () =>
                deletePayment(payment.paymentId);

            actionCell.append(editButton, deleteButton);
            row.appendChild(actionCell);

            tbody.appendChild(row);
        });

    } catch (error) {
        console.error("Payment loading error:", error);
        alert("Unable to load payments: " + error.message);
    }
}


// Add or Update Payment
async function savePayment(event) {
    event.preventDefault();

    const emiIdValue = document.getElementById("emiId").value;

    const payment = {
        loanId: Number(document.getElementById("loanId").value),

        emiId: emiIdValue ? Number(emiIdValue) : null,

        transactionReference:
            document.getElementById("transactionReference").value.trim(),

        amount: Number(document.getElementById("amount").value),

        paymentMode: document.getElementById("paymentMode").value,

        paymentStatus: document.getElementById("paymentStatus").value,

        paymentDate:
            document.getElementById("paymentDate").value,

        remarks:
            document.getElementById("remarks").value.trim()
    };

    try {
        const url = editingPaymentId
            ? `${API_URL}/${editingPaymentId}`
            : API_URL;

        const response = await fetch(url, {
            method: editingPaymentId ? "PUT" : "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(payment)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert(
            editingPaymentId
                ? "Payment updated successfully!"
                : "Payment added successfully!"
        );

        resetPaymentForm();
        loadPayments();

    } catch (error) {
        console.error("Save payment error:", error);
        alert("Payment not saved: " + error.message);
    }
}


// Edit Payment
function editPayment(payment) {
    editingPaymentId = payment.paymentId;

    document.getElementById("loanId").value =
        payment.loanId ?? "";

    document.getElementById("emiId").value =
        payment.emiId ?? "";

    document.getElementById("transactionReference").value =
        payment.transactionReference ?? "";

    document.getElementById("amount").value =
        payment.amount ?? "";

    document.getElementById("paymentMode").value =
        payment.paymentMode ?? "";

    document.getElementById("paymentStatus").value =
        payment.paymentStatus ?? "";

    document.getElementById("paymentDate").value =
        payment.paymentDate
            ? payment.paymentDate.substring(0, 16)
            : "";

    document.getElementById("remarks").value =
        payment.remarks ?? "";

    document.getElementById("formHeading").textContent =
        "Update Payment";

    document.getElementById("submitButton").textContent =
        "Update Payment";

    document.getElementById("cancelEdit").style.display =
        "inline-block";

    window.scrollTo({ top: 0, behavior: "smooth" });
}


// Delete Payment
async function deletePayment(paymentId) {
    if (!confirm("Are you sure you want to delete this payment?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${paymentId}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Payment deleted successfully!");
        loadPayments();

    } catch (error) {
        console.error("Delete payment error:", error);
        alert("Payment not deleted: " + error.message);
    }
}


// Reset Form
function resetPaymentForm() {
    document.getElementById("paymentForm").reset();

    editingPaymentId = null;

    document.getElementById("formHeading").textContent =
        "Add New Payment";

    document.getElementById("submitButton").textContent =
        "Add Payment";

    document.getElementById("cancelEdit").style.display =
        "none";
}


// Page Initialization
document.addEventListener("DOMContentLoaded", () => {

    document.getElementById("paymentForm")
        .addEventListener("submit", savePayment);

    document.getElementById("refreshPayments")
        .addEventListener("click", loadPayments);

    document.getElementById("cancelEdit")
        .addEventListener("click", resetPaymentForm);

    loadPayments();
});
