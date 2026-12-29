const API_URL =
    "https://employee-leave-management-system-production-24d206bc.up.railway.app";


document.getElementById("registerForm")
    .addEventListener("submit", async function(event) {

    event.preventDefault();

    const message = document.getElementById("message");

    const employee = {
        name: document.getElementById("name").value.trim(),
        email: document.getElementById("email").value.trim(),
        password: document.getElementById("password").value
    };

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

        const resultText = await response.text();

        let result = {};

        try {
            result = JSON.parse(resultText);
        } catch (error) {
            result = {};
        }

        if (response.ok) {
            message.textContent = "Registration successful!";
            document.getElementById("registerForm").reset();
        } else {
            message.textContent =
                result.message ||
                result.error ||
                "Registration failed. HTTP " + response.status;
        }

    } catch (error) {
        console.error("Registration error:", error);

        message.textContent =
            "Connection error: Check Railway server and CORS settings.";
    }
});
