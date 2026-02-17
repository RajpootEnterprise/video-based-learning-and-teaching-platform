const btn = document.querySelector('#btn');
const form = document.querySelector('#signup-form');

const full_name = document.querySelector('#full_name');
const email = document.querySelector('#email');
const password = document.querySelector('#password');

let nameError = document.querySelector('#nameError');
let emailError = document.querySelector('#emailError');
let passwordError = document.querySelector('#passwordError');

const namePattern = /^[a-zA-Z\s]{3,}$/; // Name must be at least 3 characters long
const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/; // Basic email validation
const passwordPattern = /^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d]{8,}$/; // Minimum 8 characters, at least one letter and one number

let isNameCorrect = false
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


full_name.addEventListener('focus', () => {
    full_name.classList.remove('error');
    nameError.style.visibility = 'hidden';
});
full_name.addEventListener('blur', () => {
    isNameCorrect = validate(full_name, namePattern, nameError);
});


email.addEventListener('focus', () => {
    email.classList.remove('error');
    emailError.style.visibility = 'hidden';
});
email.addEventListener('blur', () => {
    isEmailCorrect = validate(email, emailPattern, emailError);
});
// email.addEventListener('input', () => {
//     fetch('emailAlreadyRegisteredCheck.do').then(() => {}).catch(() => {});
// });


password.addEventListener('focus', () => {
    password.classList.remove('error');
    passwordError.style.visibility = 'hidden';
});
password.addEventListener('blur', () => {
    isPasswordCorrect = validate(password, passwordPattern, passwordError);
});

const validateForm = () => {
    let isValid = false;
    if (isNameCorrect && isEmailCorrect && isPasswordCorrect) {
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