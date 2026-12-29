const API_URL =
    "https://employee-leave-management-system-production-24d206bc.up.railway.app";

// Employee authentication
function getAuthHeader() {
    const email = document.getElementById("email").value;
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
        reason: document.getElementById("reason").value
    };

    const auth = getAuthHeader();

    try {
        const response = await fetch(API_URL + "/api/leaves", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                "Authorization": auth
            },
            body: JSON.stringify(leave)
        });

        if (response.ok) {
            message.textContent = "Leave request submitted successfully!";
            document.getElementById("leaveForm").reset();
        } else {
            message.textContent =
                "Leave request failed. Check your login details and dates.";
        }

    } catch (error) {
        message.textContent = "Unable to connect to the server.";
    }
});

// View leave history
document.getElementById("historyButton")
    .addEventListener("click", async function() {

    const history = document.getElementById("history");
    const auth = getAuthHeader();

    try {
        const response = await fetch(API_URL + "/api/leaves/my", {
            method: "GET",
            headers: {
                "Authorization": auth
            }
        });

        if (!response.ok) {
            history.textContent = "Unable to load leave history.";
            return;
        }

        const records = await response.json();

        history.replaceChildren();

        if (records.length === 0) {
            history.textContent = "No leave requests found.";
            return;
        }

        records.forEach(leave => {
            const item = document.createElement("div");

            item.textContent =
                "Start: " + leave.startDate +
                " | End: " + leave.endDate +
                " | Reason: " + leave.reason +
                " | Status: " + leave.status;

            history.appendChild(item);
        });

    } catch (error) {
        history.textContent = "Unable to connect to the server.";
    }
});
