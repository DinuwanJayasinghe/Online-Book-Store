document.addEventListener("DOMContentLoaded", function () {
    const form = document.getElementById("signup-form");
    const username = document.getElementById("username");
    const password = document.getElementById("password");
    const conPassword = document.getElementById("con_password");
    const messageBox = document.getElementById("message");

    form.addEventListener("submit", function (event) {
        event.preventDefault();
        messageBox.innerHTML = "";
        messageBox.style.display = "none";

        let errors = [];

        // Email validation
        const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!emailPattern.test(username.value)) {
            errors.push("Invalid email format");
        }

        // Password validation
        if (password.value.length < 6) {
            errors.push("Password must be at least 6 characters long");
        }

        // Confirm password validation
        if (password.value !== conPassword.value) {
            errors.push("Passwords do not match");
        }

        if (errors.length > 0) {
            displayMessage(errors.join("<br>"), "error");
        } else {
            displayMessage("Sign-up successful!", "success");
            form.reset();
        }
    });

    function displayMessage(msg, type) {
        messageBox.innerHTML = msg;
        messageBox.style.display = "block";
        if (type === "error") {
            messageBox.style.backgroundColor = "#FFCCCC"; // Light red
            messageBox.style.color = "#CC0000"; // Dark red
        } else {
            messageBox.style.backgroundColor = "#CCFFCC"; // Light green
            messageBox.style.color = "#006600"; // Dark green
        }
    }
});
