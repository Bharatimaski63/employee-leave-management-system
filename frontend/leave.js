const API_URL =
    "https://employee-leave-management-system-production-24d206bc.up.railway.app";

// Employee authentication
function getAuthHeader() {
    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;

    return "Basic " + btoa(email + ":" + password);
}

// Apply for leave
document.getElementById("leaveForm")
    .addEventListener("submit", async function(event) {

    event.preventDefault();

    const message = document.getElementById("message");

    const leave = {
        startDate: document.getElementById("startDate").value,
        endDate: document.getElementById("endDate").value,
        reason: document.getElementById("reason").value.trim()
    };

    message.textContent = "Submitting leave request...";

    try {
        const response = await fetch(API_URL + "/api/leaves", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                "Authorization": getAuthHeader()
            },
            body: JSON.stringify(leave)
        });

        if (response.ok) {
            message.textContent =
                "Leave request submitted successfully!";

            // Clear only leave details.
            // Keep employee email and password.
            document.getElementById("startDate").value = "";
            document.getElementById("endDate").value = "";
            document.getElementById("reason").value = "";

        } else {
            message.textContent =
                "Submission failed. HTTP " + response.status;
        }

    } catch (error) {
        message.textContent =
            "Connection error. Please check the server.";
    }
});

// View leave history
document.getElementById("historyButton")
    .addEventListener("click", async function() {

    const history = document.getElementById("history");

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;

    if (!email || !password) {
        history.textContent =
            "Please enter your employee email and password.";
        return;
    }

    history.textContent = "Loading leave history...";

    try {
        const response = await fetch(API_URL + "/api/leaves/my", {
            method: "GET",
            headers: {
                "Authorization": getAuthHeader()
            }
        });

        if (!response.ok) {
            history.textContent =
                "Unable to load history. HTTP " + response.status;
            return;
        }

        const records = await response.json();

        history.replaceChildren();

        if (records.length === 0) {
            history.textContent = "No leave requests found.";
            return;
        }

        records.forEach(leave => {

            const card = document.createElement("div");
            card.style.background = "#ffffff";
            card.style.padding = "16px";
            card.style.margin = "12px 0";
            card.style.borderRadius = "10px";
            card.style.border = "1px solid #dce5f2";

            const title = document.createElement("h3");
            title.textContent =
                "Leave Application #" + leave.id;

            const details = document.createElement("p");
            details.textContent =
                "Start Date: " + leave.startDate +
                " | End Date: " + leave.endDate;

            const reason = document.createElement("p");
            reason.textContent =
                "Reason: " + leave.reason;

            const status = document.createElement("p");
            status.textContent =
                "Status: " + (leave.status || "PENDING");

            status.style.fontWeight = "bold";

            const remark = document.createElement("p");
            remark.textContent =
                "Admin Remark: " +
                (leave.adminRemark || "No remark yet");

            card.append(title, details, reason, status, remark);
            history.appendChild(card);
        });

    } catch (error) {
        history.textContent =
            "Connection error: Unable to contact the server.";
    }
});
