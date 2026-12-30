
const API_URL =
    "https://employee-leave-management-system-production-24d206bc.up.railway.app";

document.getElementById("adminLoginForm")
    .addEventListener("submit", async function(event) {

    event.preventDefault();

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;
    const message = document.getElementById("message");

    message.style.color = "#1769d2";
    message.textContent = "Checking admin login...";

    const auth = btoa(email + ":" + password);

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

        if (response.ok) {
            sessionStorage.setItem("adminAuth", auth);

            message.style.color = "green";
            message.textContent = "Admin login successful!";

            window.location.href = "admin.html";

        } else if (response.status === 401) {
            message.style.color = "#c0392b";
            message.textContent = "Invalid email or password.";

        } else if (response.status === 403) {
            message.style.color = "#c0392b";
            message.textContent = "Access denied. Admin account required.";

        } else {
            message.style.color = "#c0392b";
            message.textContent =
                "Server error: HTTP " + response.status +
                ". Please check Railway logs.";
        }

    } catch (error) {
        console.error("Admin login error:", error);

        message.style.color = "#c0392b";
        message.textContent =
            "Connection error. Check server and CORS settings.";
    }
});
