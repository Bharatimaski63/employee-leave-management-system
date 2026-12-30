
const API_URL =
    "https://employee-leave-management-system-production-24d206bc.up.railway.app";

document.addEventListener("DOMContentLoaded", function () {

    const form = document.getElementById("registerForm");
    const message = document.getElementById("message");

    if (!form || !message) {
        console.error("Registration form not found.");
        return;
    }

    form.addEventListener("submit", async function (event) {

        event.preventDefault();

        const employee = {
            name: document.getElementById("name").value.trim(),
            email: document.getElementById("email").value.trim(),
            password: document.getElementById("password").value
        };

        message.style.color = "#1769d2";
        message.textContent = "Registering...";

        try {
            const response = await fetch(
                API_URL + "/api/employees/register",
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(employee)
                }
            );

            const result = await response.json();

            if (response.ok) {
                message.style.color = "green";
                message.textContent = "Registration successful!";
                form.reset();
            } else {
                message.style.color = "red";
                message.textContent =
                    result.message ||
                    result.error ||
                    "Registration failed: HTTP " + response.status;
            }

        } catch (error) {
            console.error(error);
            message.style.color = "red";
            message.textContent =
                "Connection error. Please check your server.";
        }
    });
});
