
const API_URL =
    "https://employee-leave-management-system-production-24d206bc.up.railway.app";

const auth = sessionStorage.getItem("adminAuth");

if (!auth) {
    window.location.href = "admin-login.html";
}

const headers = {
    "Authorization": "Basic " + auth,
    "Content-Type": "application/json"
};

// Load all employee leave requests
async function loadLeaves() {
    const message = document.getElementById("message");
    const table = document.getElementById("leaveTableBody");

    message.textContent = "Loading leave requests...";
    table.replaceChildren();

    try {
        const response = await fetch(
            API_URL + "/api/admin/leaves",
            { headers }
        );

        if (response.status === 401 || response.status === 403) {
            message.textContent = "Admin login required.";
            logout();
            return;
        }

        if (!response.ok) {
            throw new Error("HTTP " + response.status);
        }

        const leaves = await response.json();

        if (leaves.length === 0) {
            message.textContent = "No leave requests found.";
            return;
        }

        message.textContent = "Leave requests loaded.";

        leaves.forEach(leave => {
            const row = document.createElement("tr");

            const values = [
                leave.employee?.id ?? leave.employeeId ?? "-",
                leave.startDate ?? "-",
                leave.endDate ?? "-",
                leave.reason ?? "-",
                leave.status ?? "PENDING",
                leave.adminRemark ?? "-"
            ];

            values.forEach(value => {
                const cell = document.createElement("td");
                cell.textContent = String(value);
                row.appendChild(cell);
            });

            const actionCell = document.createElement("td");

            if (String(leave.status).toUpperCase() === "PENDING") {
                const approveButton = document.createElement("button");
                approveButton.textContent = "Approve";
                approveButton.onclick = () =>
                    updateLeave(leave.id, "approve");

                const rejectButton = document.createElement("button");
                rejectButton.textContent = "Reject";
                rejectButton.onclick = () =>
                    updateLeave(leave.id, "reject");

                actionCell.append(approveButton, rejectButton);
            } else {
                actionCell.textContent = "Decision completed";
            }

            row.appendChild(actionCell);
            table.appendChild(row);
        });

    } catch (error) {
        message.textContent =
            "Unable to load leave requests: " + error.message;
    }
}

// Approve or reject a leave request
async function updateLeave(id, decision) {
    const remark = prompt("Enter admin remark:");

    if (remark === null) return;

    try {
        const query = new URLSearchParams({ remark });

        const response = await fetch(
            API_URL + "/api/admin/leaves/" +
            id + "/" + decision + "?" + query,
            {
                method: "PUT",
                headers
            }
        );

        if (!response.ok) {
            throw new Error("HTTP " + response.status);
        }

        alert("Leave " + decision + "d successfully!");

        loadLeaves();

    } catch (error) {
        alert("Unable to update leave: " + error.message);
    }
}

// Admin logout
function logout() {
    sessionStorage.removeItem("adminAuth");
    window.location.href = "admin-login.html";
}

// Load requests when dashboard opens
loadLeaves();
