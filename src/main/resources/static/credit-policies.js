
const API_URL = "/api/credit-policies";

// Load all credit policies
async function loadCreditPolicies() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch credit policies");
        }

        const policies = await response.json();
        const tbody = document.getElementById("policyTableBody");

        tbody.innerHTML = "";

        policies.forEach(policy => {
            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${policy.policyId ?? ""}</td>
                <td>${policy.policyName ?? ""}</td>
                <td>${policy.policyCode ?? ""}</td>
                <td>${policy.minLoanAmount ?? ""}</td>
                <td>${policy.maxLoanAmount ?? ""}</td>
                <td>${policy.interestRate ?? ""}%</td>
                <td>${policy.minCreditScore ?? ""}</td>
                <td>${policy.maxTenureMonths ?? ""} Months</td>
                <td>${policy.active ? "ACTIVE" : "INACTIVE"}</td>
            `;

            tbody.appendChild(row);
        });

    } catch (error) {
        console.error("Error loading policies:", error);
        alert("Unable to load credit policies. Check backend.");
    }
}

// Add new credit policy
async function addCreditPolicy(event) {
    event.preventDefault();

    const policy = {
        policyName: document.getElementById("policyName").value.trim(),
        policyCode: document.getElementById("policyCode").value.trim(),
        minLoanAmount: Number(document.getElementById("minLoanAmount").value),
        maxLoanAmount: Number(document.getElementById("maxLoanAmount").value),
        interestRate: Number(document.getElementById("interestRate").value),
        minCreditScore: Number(document.getElementById("minCreditScore").value),
        maxTenureMonths: Number(document.getElementById("maxTenureMonths").value),
        active: document.getElementById("active").value === "true"
    };

    if (policy.minLoanAmount > policy.maxLoanAmount) {
        alert("Minimum loan amount cannot exceed maximum loan amount.");
        return;
    }

    try {
        const response = await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(policy)
        });

        if (!response.ok) {
            const errorMessage = await response.text();
            throw new Error(errorMessage);
        }

        alert("Credit Policy added successfully!");

        document.getElementById("creditPolicyForm").reset();

        loadCreditPolicies();

    } catch (error) {
        console.error("Error adding policy:", error);
        alert("Credit Policy not added: " + error.message);
    }
}

// Page initialization
document.addEventListener("DOMContentLoaded", () => {

    const form = document.getElementById("creditPolicyForm");
    const refreshButton = document.getElementById("refreshPolicies");

    if (form) {
        form.addEventListener("submit", addCreditPolicy);
    }

    if (refreshButton) {
        refreshButton.addEventListener("click", loadCreditPolicies);
    }

    loadCreditPolicies();
});
