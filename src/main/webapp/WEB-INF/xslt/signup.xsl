<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html"
                encoding="UTF-8"
                doctype-system="about:legacy-compat"
                omit-xml-declaration="yes"/>

    <xsl:template match="/">
        <html lang="en">
            <head>
                <meta charset="UTF-8"/>
                <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
                <title>WarrantyConnect - Sign Up</title>
                <link rel="stylesheet" href="css/auth.css?v=2"/>
            </head>

            <body>
                <main class="auth-container">
                    <section class="auth-card">

                        <h1>Create Account</h1>
                        <p class="subtitle">Join WarrantyConnect</p>

                        <!-- Change action if your servlet is mapped differently -->
                        <form id="signupForm" action="register" method="post" novalidate="novalidate">

                            <div class="form-group">
                                <label for="fullName">Full Name</label>
                                <input type="text"
                                       id="fullName"
                                       name="fullName"
                                       placeholder="Enter your full name"
                                       autocomplete="name"
                                       required="required"/>
                            </div>

                            <div class="form-group">
                                <label for="email">Email Address</label>
                                <input type="email"
                                       id="email"
                                       name="email"
                                       placeholder="Enter your email"
                                       autocomplete="username"
                                       required="required"/>
                            </div>

                            <div class="form-group">
                                <label for="password">Password</label>

                                <div class="password-wrapper">
                                    <input type="password"
                                           id="password"
                                           name="password"
                                           placeholder="Create a password (min 8 characters)"
                                           autocomplete="new-password"
                                           minlength="8"
                                           required="required"/>

                                    <button type="button"
                                            class="password-toggle"
                                            aria-label="Show password"
                                            aria-pressed="false">

                                        <svg class="eye-open"
                                             xmlns="http://www.w3.org/2000/svg"
                                             viewBox="0 0 24 24" fill="none"
                                             stroke="currentColor" stroke-width="2"
                                             stroke-linecap="round" stroke-linejoin="round">
                                            <path d="M2 12s3.5-7 10-7 10 7 10 7-3.5 7-10 7-10-7-10-7z"/>
                                            <circle cx="12" cy="12" r="3"/>
                                        </svg>

                                        <svg class="eye-closed"
                                             xmlns="http://www.w3.org/2000/svg"
                                             viewBox="0 0 24 24" fill="none"
                                             stroke="currentColor" stroke-width="2"
                                             stroke-linecap="round" stroke-linejoin="round">
                                            <path d="M3 3l18 18"/>
                                            <path d="M10.58 10.58a2 2 0 0 0 2.83 2.83"/>
                                            <path d="M9.88 5.09A10.9 10.9 0 0 1 12 5c6.5 0 10 7 10 7a13.2 13.2 0 0 1-3.17 3.9"/>
                                            <path d="M6.61 6.61C3.6 8.4 2 12 2 12s3.5 7 10 7a10.9 10.9 0 0 0 4.12-.8"/>
                                        </svg>
                                    </button>
                                </div>
                            </div>

                            <div class="form-group">
                                <label for="role">Account Type</label>
                                <select id="role" name="role" required="required">
                                    <option value="">Select Account Type</option>
                                    <option value="CUSTOMER">Customer</option>
                                    <option value="SHOP">Shop</option>
                                </select>
                            </div>

                            <button type="submit">Create Account</button>

                            <p id="message" class="message" aria-live="polite"></p>
                        </form>

                        <p class="switch-page">
                            Already have an account? <a href="signin">Sign In</a>
                        </p>

                    </section>
                </main>

                <script>
                    const params = new URLSearchParams(window.location.search);
                    const message = document.getElementById("message");

                    if (params.get("error") === "exists") {
                    message.textContent = "This email address is already registered.";
                    } else if (params.get("error") === "invalid") {
                    message.textContent = "Please check your registration details.";
                    } else if (params.get("error") === "server") {
                    message.textContent = "Registration failed. Please try again.";
                    }
                    else if (params.get("registered") === "1") {
                    message.textContent = "Registration successful. Please sign in.";
                    }
                </script>

                <script src="js/auth.js?v=2"></script>

            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>