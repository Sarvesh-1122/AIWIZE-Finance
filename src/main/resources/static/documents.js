
const API_URL = "/api/loan-documents";

let editingDocumentId = null;


// Load All Documents
async function loadDocuments() {

    const tbody = document.getElementById("documentTableBody");

    try {

        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const documents = await response.json();

        tbody.innerHTML = "";

        documents.forEach(doc => {

            const row = document.createElement("tr");

            const values = [
                doc.documentId,
                doc.loanId,
                doc.documentType,
                doc.documentName,
                doc.filePath,
                doc.fileSize,
                doc.contentType,
                doc.verificationStatus,
                doc.remarks
            ];

            values.forEach(value => {

                const td = document.createElement("td");

                td.textContent = value ?? "";

                row.appendChild(td);

            });

            // Actions
            const actionCell = document.createElement("td");

            const editButton = document.createElement("button");

            editButton.type = "button";
            editButton.textContent = "Edit";
            editButton.onclick = () => editDocument(doc);

            const deleteButton = document.createElement("button");

            deleteButton.type = "button";
            deleteButton.textContent = "Delete";
            deleteButton.onclick = () =>
                deleteDocument(doc.documentId);

            actionCell.append(editButton, deleteButton);

            row.appendChild(actionCell);

            tbody.appendChild(row);

        });

    } catch (error) {

        console.error("Document loading error:", error);

        alert("Unable to load documents: " + error.message);

    }

}


// Add or Update Document
async function saveDocument(event) {

    event.preventDefault();

    const documentData = {

        loanId: Number(
            document.getElementById("loanId").value
        ),

        documentType:
            document.getElementById("documentType").value,

        documentName:
            document.getElementById("documentName").value.trim(),

        filePath:
            document.getElementById("filePath").value.trim(),

        fileSize: document.getElementById("fileSize").value
            ? Number(document.getElementById("fileSize").value)
            : null,

        contentType:
            document.getElementById("contentType").value.trim(),

        verificationStatus:
            document.getElementById("verificationStatus").value,

        remarks:
            document.getElementById("remarks").value.trim()

    };

    try {

        const url = editingDocumentId
            ? `${API_URL}/${editingDocumentId}`
            : API_URL;

        const response = await fetch(url, {

            method: editingDocumentId ? "PUT" : "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(documentData)

        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert(
            editingDocumentId
                ? "Document updated successfully!"
                : "Document added successfully!"
        );

        resetDocumentForm();

        loadDocuments();

    } catch (error) {

        console.error("Save document error:", error);

        alert("Document not saved: " + error.message);

    }

}


// Edit Document
function editDocument(doc) {

    editingDocumentId = doc.documentId;

    document.getElementById("loanId").value =
        doc.loanId ?? "";

    document.getElementById("documentType").value =
        doc.documentType ?? "";

    document.getElementById("documentName").value =
        doc.documentName ?? "";

    document.getElementById("filePath").value =
        doc.filePath ?? "";

    document.getElementById("fileSize").value =
        doc.fileSize ?? "";

    document.getElementById("contentType").value =
        doc.contentType ?? "";

    document.getElementById("verificationStatus").value =
        doc.verificationStatus ?? "";

    document.getElementById("remarks").value =
        doc.remarks ?? "";

    document.getElementById("formHeading").textContent =
        "Update Loan Document";

    document.getElementById("submitButton").textContent =
        "Update Document";

    document.getElementById("cancelEdit").style.display =
        "inline-block";

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });

}


// Delete Document
async function deleteDocument(documentId) {

    if (!confirm("Are you sure you want to delete this document?")) {
        return;
    }

    try {

        const response = await fetch(
            `${API_URL}/${documentId}`,
            {
                method: "DELETE"
            }
        );

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Document deleted successfully!");

        loadDocuments();

    } catch (error) {

        console.error("Delete document error:", error);

        alert("Document not deleted: " + error.message);

    }

}


// Reset Form
function resetDocumentForm() {

    document.getElementById("documentForm").reset();

    editingDocumentId = null;

    document.getElementById("formHeading").textContent =
        "Add New Loan Document";

    document.getElementById("submitButton").textContent =
        "Add Document";

    document.getElementById("cancelEdit").style.display =
        "none";

}


// Page Initialization
document.addEventListener("DOMContentLoaded", () => {

    document.getElementById("documentForm")
        .addEventListener("submit", saveDocument);

    document.getElementById("refreshDocuments")
        .addEventListener("click", loadDocuments);

    document.getElementById("cancelEdit")
        .addEventListener("click", resetDocumentForm);

    loadDocuments();

});
