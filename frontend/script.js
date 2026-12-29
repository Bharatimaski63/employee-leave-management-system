
const API_URL = "https://app-be396f0f3691fd2b.up.railway.app";

document.getElementById("registerForm")
    .addEventListener("submit", async function(event) {

    event.preventDefault();

    const employee = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        password: document.getElementById("password").value
    };

    const message = document.getElementById("message");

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
            message.textContent = "Registration successful!";
            document.getElementById("registerForm").reset();
        } else {
            message.textContent =
                result.message || result.error || "Registration failed.";
        }

    } catch (error) {
        message.textContent =
            "Unable to connect to the server. Please try again.";
    }
});
