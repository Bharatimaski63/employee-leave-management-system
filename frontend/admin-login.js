
const API_URL =
    "https://employee-leave-management-system-production-24d206bc.up.railway.app";

document.getElementById("adminLoginForm")
    .addEventListener("submit", async function(event) {

    event.preventDefault();

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;
    const message = document.getElementById("message");

    message.textContent = "Checking login...";

    try {
        const response = await fetch(API_URL + "/api/admin/leaves", {
            method: "GET",
            headers: {
                "Authorization": "Basic " + btoa(email + ":" + password)
            }
        });

        if (response.ok) {
            const leaves = await response.json();

            if (!sessionStorage.getItem("adminAuth")) {
                sessionStorage.setItem(
                    "adminAuth",
                    btoa(email + ":" + password)
                );
            }

            window.location.href = "admin.html";

        } else if (response.status === 401 || response.status === 403) {
            message.textContent = "Invalid admin email or password.";
        } else {
            message.textContent = "Login failed. HTTP " + response.status;
        }

    } catch (error) {
        message.textContent = "Unable to connect to the server.";
    }
});
