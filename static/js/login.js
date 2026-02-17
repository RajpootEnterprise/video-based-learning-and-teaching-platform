const btn = document.querySelector('#btn');
const form = document.querySelector('#signin-form');

const email = document.querySelector('#email');
const password = document.querySelector('#password');

let emailError = document.querySelector('#emailError');
let passwordError = document.querySelector('#passwordError');

const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/; // Basic email validation
const passwordPattern = /^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d]{8,}$/; // Minimum 8 characters, at least one letter and one number

let isEmailCorrect = false
let isPasswordCorrect = false;


const validate = (field, fieldPattern, fieldError) => {
    if (!fieldPattern.test(field.value)) {
        field.classList.add('error');
        fieldError.style.visibility = 'visible';
        return false;
    }
    return true;
};

email.addEventListener('focus', () => {
    email.classList.remove('error');
    emailError.style.visibility = 'hidden';
});
email.addEventListener('blur', () => {
    isEmailCorrect = validate(email, emailPattern, emailError);
});

password.addEventListener('focus', () => {
    password.classList.remove('error');
    passwordError.style.visibility = 'hidden';
});
password.addEventListener('blur', () => {
    isPasswordCorrect = validate(password, passwordPattern, passwordError);
});

const validateForm = () => {
    let isValid = false;
    if (isEmailCorrect && isPasswordCorrect) {
        isValid = true;
    }
    return isValid;
};

form.addEventListener('submit', (event) => {
    event.preventDefault();
    const recaptchaResponse = grecaptcha.getResponse(); // Get reCAPTCHA response token
    if (recaptchaResponse.length === 0) {
        alert('Please complete the reCAPTCHA!');
        return;
    }
    if (validateForm()) {
        form.submit();
    }
});