// Admin login form script
document.getElementById('admin-login-form').addEventListener('submit', function(e) {
  e.preventDefault();

  const username = document.getElementById('username').value;
  const password = document.getElementById('password').value;

  // Check if username and password are not empty
  if (username === '' || password === '') {
    alert('Please fill in both username and password.');
    return;
  }

  // Simulate authentication
  if (username === 'admin' && password === 'password') {
    alert('Login successful!');
    window.location.href = 'admin-dashboard.html';
  } else {
    alert('Invalid credentials. Please try again.');
  }
});

//check password is valid or not
document.getElementById('password').addEventListener('input', function() {
  const password = document.getElementById('password').value;
  if (password.length < 8) {
    document.getElementById('password-error').innerHTML = 'Password must be at least 8 characters long.';
  } else {
    document.getElementById('password-error').innerHTML = '';
  }
  // check password contains at least one uppercase letter, one lowercase letter, one number, and one special character
  const regex = /^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*]).{8,}$/;
  if (!regex.test(password)) {
    document.getElementById('password-error').innerHTML = 'Password must contain at least one uppercase letter, one lowercase letter, one number, and one special character.';
  }
  // check if password and confirm password match
  const confirmPassword = document.getElementById('confirm-password').value;
  if (password !== confirmPassword) {
    document.getElementById('password-error').innerHTML = 'Passwords do not match.';
  } else {
    document.getElementById('password-error').innerHTML = '';
  }
  // check if password is in a common password list
  const commonPasswords = ['password', '123456', 'qwerty', 'letmein', 'admin', 'welcome', 'monkey', 'login', 'password1', 'iloveyou', 'admin123', 'welcome1', 'letmein123', 'password123', '123456789', '1234567890', '1234567', '12345678', '123123', '12345', '123456789123', '1234567891234', '12345678912345', '123456789123456', '1234567891234567', '12345678912345678', '123456789123456789', '1234567891234567890'];
  if (commonPasswords.includes(password)) {
    document.getElementById('password-error').innerHTML = 'Password is too common.';
  } else {
    document.getElementById('password-error').innerHTML = '';
  }
});

