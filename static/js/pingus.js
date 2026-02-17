// Step 1: Validate Email
document.getElementById("email-button").addEventListener('click', () => {
    let email = document.getElementById('email').value;
    let emailError = document.getElementById('email-error');
    let emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (emailRegex.test(email)) {
        emailError.textContent = '';
        document.getElementById('email-step').classList.remove('active');
        document.getElementById('phone-step').classList.add('active');
    } else {
        emailError.textContent = 'Please enter a valid email address.';
    }
});

// Step 2: Send OTP
document.getElementById("otp-button").addEventListener('click', () => {
    let phone = document.getElementById('phone').value;
    let phoneError = document.getElementById('phone-error');
    let phoneRegex = /^\(?(\d{3})\)?[- ]?(\d{3})[- ]?(\d{4})$/;
    if (phoneRegex.test(phone)) {
        phoneError.textContent = '';
        document.getElementById('otp-step').style.display = 'block';
        // Simulate sending OTP (Here you'd integrate actual OTP service)
        alert('OTP sent to your phone!');
        let otpButton = document.getElementById('otp-button');
        otpButton.style.display = 'none';
    } else {
        phoneError.textContent = 'Please enter a valid phone number.';
    }
});

// Step 3: Validate OTP
document.getElementById("otp-validate-button").addEventListener('click', () => {
    let otp = document.getElementById('otp').value;
    let otpError = document.getElementById('otp-error');

    // Simulate OTP validation (Replace with real OTP validation)
    if (otp === '123456') {
        otpError.textContent = '';
        document.getElementById('phone-step').classList.remove('active');
        document.getElementById('message-step').classList.add('active');
    } else {
        otpError.textContent = 'Invalid OTP. Please try again.';
    }
});

// Step 3: Submit the form
document.getElementById("send-message").addEventListener('click', () => {
    let message = document.getElementById('message').value;
    if (message) {
        alert('Message sent successfully!');
    }
});