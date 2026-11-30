<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <!-- Configure the XSLT output as an HTML document. -->
    <xsl:output method="html"
                encoding="UTF-8"
                doctype-system="about:legacy-compat"
                omit-xml-declaration="yes"/>

    <!-- Match the XML document root and generate the sign-in page. -->
    <xsl:template match="/">

        <html lang="en">

            <head>

                <!-- Set the page encoding and responsive viewport. -->
                <meta charset="UTF-8"/>
                <meta name="viewport" content="width=device-width, initial-scale=1.0"/>

                <!-- Set the browser tab title. -->
                <title>WarrantyConnect - Sign In</title>

                <!-- Load the authentication page stylesheet. -->
                <link rel="stylesheet" href="css/auth.css?v=2"/>

            </head>

            <body>

                <!-- Main container for the authentication screen. -->
                <main class="auth-container">

                    <!-- Card containing the sign-in form. -->
                    <section class="auth-card">

                        <h1>WarrantyConnect</h1>

                        <p class="subtitle">
                            Sign in to manage your warranty claims
                        </p>

                        <!-- Submit login credentials to LoginServlet using POST. -->
                        <form id="signinForm"
                              action="login"
                              method="post"
                              novalidate="novalidate">

                            <!-- Email input field. -->
                            <div class="form-group">

                                <label for="email">Email Address</label>

                                <input type="email"
                                       id="email"
                                       name="email"
                                       placeholder="Enter your email"
                                       autocomplete="username"
                                       required="required"/>

                            </div>

                            <!-- Password input field with visibility control. -->
                            <div class="form-group">

                                <label for="password">Password</label>

                                <div class="password-wrapper">

                                    <!-- Collect the user's password. -->
                                    <input type="password"
                                           id="password"
                                           name="password"
                                           placeholder="Enter your password"
                                           autocomplete="current-password"
                                           required="required"/>

                                    <!-- Button used by JavaScript to show or hide the password. -->
                                    <button type="button"
                                            class="password-toggle"
                                            aria-label="Show password"
                                            aria-pressed="false">

                                        <!-- Display the open-eye icon when the password is hidden. -->
                                        <svg class="eye-open"
                                             xmlns="http://www.w3.org/2000/svg"
                                             viewBox="0 0 24 24"
                                             fill="none"
                                             stroke="currentColor"
                                             stroke-width="2"
                                             stroke-linecap="round"
                                             stroke-linejoin="round">

                                            <path d="M2 12s3.5-7 10-7 10 7 10 7-3.5 7-10 7-10-7-10-7z"/>
                                            <circle cx="12" cy="12" r="3"/>

                                        </svg>

                                        <!-- Display the crossed-eye icon when the password is visible. -->
                                        <svg class="eye-closed"
                                             xmlns="http://www.w3.org/2000/svg"
                                             viewBox="0 0 24 24"
                                             fill="none"
                                             stroke="currentColor"
                                             stroke-width="2"
                                             stroke-linecap="round"
                                             stroke-linejoin="round">

                                            <path d="M3 3l18 18"/>
                                            <path d="M10.58 10.58a2 2 0 0 0 2.83 2.83"/>
                                            <path d="M9.88 5.09A10.9 10.9 0 0 1 12 5c6.5 0 10 7 10 7a13.2 13.2 0 0 1-3.17 3.9"/>
                                            <path d="M6.61 6.61C3.6 8.4 2 12 2 12s3.5 7 10 7a10.9 10.9 0 0 0 4.12-.8"/>

                                        </svg>

                                    </button>

                                </div>

                            </div>

                            <!-- Submit the email and password to the backend. -->
                            <button type="submit">Sign In</button>

                            <!-- Display validation, login, and registration messages. -->
                            <p id="message"
                               class="message"
                               aria-live="polite"></p>

                        </form>

                        <!-- Provide navigation to the registration page. -->
                        <p class="switch-page">
                            Don't have an account?
                            <a href="signup">Create Account</a>
                        </p>

                    </section>

                </main>

                <!-- Display server-side login and registration feedback. -->
                <script>
                    const params = new URLSearchParams(window.location.search);
                    const message = document.getElementById("message");

                    if (params.get("error") === "invalid") {
                    message.textContent = "Invalid email or password.";
                    } else if (params.get("error") === "server") {
                    message.textContent = "Unable to process login. Please try again.";
                    } else if (params.get("registered") === "1") {
                    message.textContent = "Registration successful. Please sign in.";
                    }
                </script>

                <!-- Load JavaScript for form validation and password visibility. -->
                <script src="js/auth.js?v=2"></script>

            </body>

        </html>

    </xsl:template>

</xsl:stylesheet>
