"use strict";

(function () {

    // ---------- Helpers ----------
    var message = document.getElementById("message");

    function showMessage(text) {
        if (message) {
            message.textContent = text;
        }
    }

    // ---------- Sign-in validation ----------
    var signinForm = document.getElementById("signinForm");

    if (signinForm) {
        signinForm.addEventListener("submit", function (event) {
            var email = document.getElementById("email").value.trim();
            var password = document.getElementById("password").value;

            if (!email || !password) {
                event.preventDefault();
                showMessage("Please enter your email and password.");
            }
        });
    }

    // ---------- Sign-up validation ----------
    var signupForm = document.getElementById("signupForm");

    if (signupForm) {
        signupForm.addEventListener("submit", function (event) {
            var fullName = document.getElementById("fullName").value.trim();
            var email = document.getElementById("email").value.trim();
            var password = document.getElementById("password").value;
            var role = document.getElementById("role").value;

            if (!fullName || !email || !password || !role) {
                event.preventDefault();
                showMessage("Please complete all fields.");
                return;
            }

            if (password.length < 8) {
                event.preventDefault();
                showMessage("Password must contain at least 8 characters.");
            }
        });
    }

    // ---------- Password show/hide ----------
    var passwordInput = document.getElementById("password");
    var toggleButton = document.querySelector(".password-toggle");

    if (passwordInput && toggleButton) {
        toggleButton.addEventListener("click", function () {
            var isHidden = passwordInput.type === "password";

            passwordInput.type = isHidden ? "text" : "password";
            toggleButton.classList.toggle("show-password", isHidden);
            toggleButton.setAttribute("aria-label", isHidden ? "Hide password" : "Show password");
            toggleButton.setAttribute("aria-pressed", String(isHidden));
        });
    }

    // ---------- Login error messages from URL (?error=...) ----------
    if (message) {
        var error = new URLSearchParams(window.location.search).get("error");

        if (error === "invalid") {
            showMessage("Invalid email or password.");
        } else if (error === "server") {
            showMessage("Unable to process login. Please try again.");
        }
    }

})();