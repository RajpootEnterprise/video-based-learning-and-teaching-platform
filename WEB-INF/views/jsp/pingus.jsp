<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ping Us - Hacker Base</title>
    <link rel="stylesheet" href="static/css/pingus.css">
</head>

<body>

    <div class="container">
        <h1 id="glitch">Ping Us</h1>

        <!-- Step 1: Email Validation -->
        <div class="step active" id="email-step">
            <label for="email">Email</label>
            <input type="email" id="email" placeholder="your.email@example.com" required>
            <div class="error-message" id="email-error"></div>
            <button class="next-btn" id="email-button">Next</button>
        </div>

        <!-- Step 2: Phone Number Validation with OTP -->
        <div class="step" id="phone-step">
            <label for="phone">Phone</label>
            <input type="tel" id="phone" placeholder="1234567890">
            <div class="error-message" id="phone-error"></div>
            <button class="next-btn" id="otp-button">Send OTP</button>

            <!-- OTP Verification -->
            <div id="otp-step" style="display:none;">
                <label for="otp">Enter OTP</label>
                <input type="text" id="otp" placeholder="123456">
                <div class="error-message" id="otp-error"></div>
                <button class="next-btn" id="otp-validate-button">Verify OTP</button>
            </div>
        </div>

        <!-- Step 3: Message Input -->
        <div class="step" id="message-step">
            <label for="message">Message</label>
            <textarea id="message" rows="4" placeholder="Type your message here..." required></textarea>
            <button class="submit-btn" id="send-message">Send Message</button>
        </div>
    </div>

    <script src="static/js/pingus.js"></script>

</body>

</html>