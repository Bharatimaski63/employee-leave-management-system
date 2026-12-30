
const API_URL =
    "https://employee-leave-management-system-production-24d206bc.up.railway.app";

const auth = sessionStorage.getItem("adminAuth");

const message = document.getElementById("message");
const tableBody = document.getElementById("leaveTableBody");

function logout() {
    sessionStorage.removeItem("adminAuth");
    window.location.href = "admin-login.html";
}

function safe(value) {
    return String(value ?? "")
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");
}

async function loadLeaves() {

    if (!auth) {
        window.location.href = "admin-login.html";
        return;
    }

    message.textContent = "Loading leave requests...";

    try {
        const response = await fetch(
            API_URL + "/api/admin/leaves",
            {
                method: "GET",
                headers: {
                    "Authorization": "Basic " + auth
                }
            }
        );

        if (response.status === 401 || response.status === 403) {
            message.textContent = "Admin authentication failed.";
            sessionStorage.removeItem("adminAuth");
            window.location.href = "admin-login.html";
            return;
        }

        if (!response.ok) {
            throw new Error("HTTP " + response.status);
        }

        const leaves = await response.json();

        tableBody.innerHTML = "";

        if (!Array.isArray(leaves) || leaves.length === 0) {
            message.textContent = "No leave applications found.";
            return;
        }

        leaves.forEach(leave => {

            const row = document.createElement("tr");

            const employeeId =
                leave.employee?.id ?? leave.employeeId ?? "-";

            const status = String(leave.status ?? "");

            const isPending =
                status.toUpperCase() === "PENDING";

            row.innerHTML = `
                <td>${safe(employeeId)}</td>
                <td>${safe(leave.startDate)}</td>
                <td>${safe(leave.endDate)}</td>
                <td>${safe(leave.reason)}</td>
                <td>${safe(status)}</td>
                <td>${safe(leave.adminRemark)}</td>
                <td>
                    ${
                        isPending
                        ? `
                            <button
                                onclick="decideLeave(${Number(leave.id)}, 'approve')">
                                Approve
                            </button>

                            <button
                                onclick="decideLeave(${Number(leave.id)}, 'reject')">
                                Reject
                            </button>
                          `
                        : "Completed"
                    }
                </td>
            `;

            tableBody.appendChild(row);
        });

        message.textContent =
            "Loaded " + leaves.length + " leave application(s).";

    } catch (error) {
        console.error(error);
        message.textContent =
            "Unable to load requests: " + error.message;
    }
}

async function decideLeave(id, decision) {

    const remark = prompt("Enter admin remark:");

    if (remark === null) {
        return;
    }

    const endpoint =
        API_URL + "/api/admin/leaves/" + id + "/" + decision;

    try {
        message.textContent = "Updating leave request...";

        const response = await fetch(
            endpoint + "?remark=" + encodeURIComponent(remark),
            {
                method: "PUT",
                headers: {
                    "Authorization": "Basic " + auth
                }
            }
        );

        if (!response.ok) {
            throw new Error("HTTP " + response.status);
        }

        message.textContent =
            "Leave request " + decision + "d successfully.";

        await loadLeaves();

    } catch (error) {
        console.error(error);
        message.textContent =
            "Update failed: " + error.message;
    }
}

loadLeaves();
