
const API_URL = "/api/employees";

// =====================================
// 1. LOAD ALL EMPLOYEES
// =====================================

async function loadEmployees() {

    const tbody = document.getElementById("employeeTableBody");

    try {

        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch employees");
        }

        const employees = await response.json();

        tbody.innerHTML = "";

        employees.forEach(employee => {

            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${employee.employeeId ?? ""}</td>
                <td>${employee.employeeCode ?? ""}</td>
                <td>${employee.fullName ?? ""}</td>
                <td>${employee.email ?? ""}</td>
                <td>${employee.phone ?? ""}</td>
                <td>${employee.designation ?? ""}</td>
                <td>${employee.branchId ?? ""}</td>
                <td>${employee.employmentStatus ?? ""}</td>
            `;

            tbody.appendChild(row);

        });

    } catch (error) {

        console.error("Error loading employees:", error);

        alert("Unable to load employees. Check backend.");

    }
}


// =====================================
// 2. ADD NEW EMPLOYEE
// =====================================

async function addEmployee(event) {

    event.preventDefault();

    const employee = {

        employeeCode: document.getElementById("employeeCode").value.trim(),

        fullName: document.getElementById("fullName").value.trim(),

        email: document.getElementById("email").value.trim(),

        phone: document.getElementById("phone").value.trim(),

        designation: document.getElementById("designation").value.trim(),

        hireDate: document.getElementById("hireDate").value,

        employmentStatus: document.getElementById("employmentStatus").value,

        branchId: Number(document.getElementById("branchId").value)

    };


    // Validate Branch ID

    if (!employee.branchId || employee.branchId <= 0) {

        alert("Please enter a valid Branch ID.");

        return;

    }


    try {

        const response = await fetch(API_URL, {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(employee)

        });


        if (!response.ok) {

            const error = await response.text();

            throw new Error(error);

        }


        alert("Employee added successfully!");

        document.getElementById("employeeForm").reset();

        await loadEmployees();


    } catch (error) {

        console.error("Error adding employee:", error);

        alert("Employee not added: " + error.message);

    }

}


// =====================================
// 3. REFRESH EMPLOYEES
// =====================================

function refreshEmployees() {

    loadEmployees();

}


// =====================================
// 4. PAGE INITIALIZATION
// =====================================

document.addEventListener("DOMContentLoaded", () => {

    const form = document.getElementById("employeeForm");

    const refreshButton = document.getElementById("refreshEmployees");


    if (form) {

        form.addEventListener("submit", addEmployee);

    }


    if (refreshButton) {

        refreshButton.addEventListener("click", refreshEmployees);

    }


    loadEmployees();

});
