
async function getCount(endpoint) {
    const response = await fetch(endpoint);

    if (!response.ok) {
        throw new Error("API error: " + endpoint);
    }

    const data = await response.json();
    return Array.isArray(data) ? data.length : 0;
}

async function loadDashboard() {
    try {
        const [customers, applications, loans, payments] =
            await Promise.all([
                getCount("/api/customers"),
                getCount("/api/loan-applications"),
                getCount("/api/loans"),
                getCount("/api/payments")
            ]);

        document.getElementById("customerCount").textContent = customers;
        document.getElementById("applicationCount").textContent = applications;
        document.getElementById("loanCount").textContent = loans;
        document.getElementById("paymentCount").textContent = payments;

        console.log("Dashboard data loaded successfully.");

    } catch (error) {
        console.error("Dashboard loading failed:", error);
        alert("Unable to load dashboard data. Please check backend APIs.");
    }
}

loadDashboard();
