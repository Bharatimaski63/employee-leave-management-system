
const API_URL =
"https://employee-leave-management-system-production-24d206bc.up.railway.app";

document.getElementById("loginForm")
.addEventListener("submit", async function(event) {

    event.preventDefault();

    const email =
        document.getElementById("email").value.trim();

    const password =
        document.getElementById("password").value;

    const message =
        document.getElementById("message");

    message.textContent = "Signing in...";

    try {
        const credentials = btoa(
            unescape(encodeURIComponent(email + ":" + password))
        );

        const response = await fetch(
            API_URL + "/api/admin/leaves",
            {
                method: "GET",
                headers: {
                    "Authorization": "Basic " + credentials
                }
            }
        );

        if (response.ok) {
            sessionStorage.setItem(
                "adminAuth",
                credentials
            );

            message.textContent = "Admin login successful!";

            window.location.href = "admin.html";

        } else if (response.status === 401) {
            message.textContent =
                "Invalid email or password.";

        } else if (response.status === 403) {
            message.textContent =
                "This account does not have admin access.";

        } else {
            message.textContent =
                "Login failed. HTTP " + response.status;
        }

    } catch (error) {
        console.error("Login error:", error);
        message.textContent =
            "Unable to connect to the server.";
    }
});
