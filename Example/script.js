// DOM elements
const loginForm = document.getElementById('loginForm');
const usernameInput = document.getElementById('username');
const passwordInput = document.getElementById('password');
const messageDiv = document.getElementById('message');

// Demo credentials (in a real application, this would be handled server-side)
const validCredentials = {
    'admin': 'password123',
    'user': 'user123',
    'demo': 'demo123'
};

// Form submission handler
loginForm.addEventListener('submit', function(e) {
    e.preventDefault();
    
    const username = usernameInput.value.trim();
    const password = passwordInput.value;
    
    // Clear previous messages
    clearMessage();
    
    // Validate inputs
    if (!validateForm(username, password)) {
        return;
    }
    
    // Simulate login process
    performLogin(username, password);
});

// Validate form inputs
function validateForm(username, password) {
    if (username === '') {
        showMessage('Please enter a username', 'error');
        usernameInput.focus();
        return false;
    }
    
    if (password === '') {
        showMessage('Please enter a password', 'error');
        passwordInput.focus();
        return false;
    }
    
    if (username.length < 3) {
        showMessage('Username must be at least 3 characters long', 'error');
        usernameInput.focus();
        return false;
    }
    
    if (password.length < 6) {
        showMessage('Password must be at least 6 characters long', 'error');
        passwordInput.focus();
        return false;
    }
    
    return true;
}

// Perform login authentication
function performLogin(username, password) {
    // Show loading state
    const loginBtn = document.getElementById('loginButton');
    const originalText = loginBtn.textContent;
    loginBtn.textContent = 'Logging in...';
    loginBtn.disabled = true;
    
    // Simulate API call delay
    setTimeout(() => {
        // Check credentials
        if (validCredentials[username] && validCredentials[username] === password) {
            showMessage('Login successful! Redirecting...', 'success');
            
            // Simulate redirect after successful login
            setTimeout(() => {
                alert('Welcome! In a real application, you would be redirected to the dashboard.');
                resetForm();
            }, 1500);
        } else {
            showMessage('Invalid username or password. Try: admin/password123', 'error');
        }
        
        // Reset button
        loginBtn.textContent = originalText;
        loginBtn.disabled = false;
    }, 1000);
}

// Show message to user
function showMessage(text, type) {
    messageDiv.textContent = text;
    messageDiv.className = `message ${type}`;
    messageDiv.style.display = 'block';
}

// Clear message
function clearMessage() {
    messageDiv.style.display = 'none';
    messageDiv.className = 'message';
}

// Reset form
function resetForm() {
    loginForm.reset();
    clearMessage();
}

// Add input event listeners for real-time validation feedback
usernameInput.addEventListener('input', function() {
    if (this.value.length >= 3) {
        this.style.borderBottomColor = '#28a745';
    } else {
        this.style.borderBottomColor = '#ddd';
    }
});

passwordInput.addEventListener('input', function() {
    if (this.value.length >= 6) {
        this.style.borderBottomColor = '#28a745';
    } else {
        this.style.borderBottomColor = '#ddd';
    }
});

// Show demo credentials on page load
window.addEventListener('load', function() {
    setTimeout(() => {
        showMessage('Demo credentials: admin/password123 or user/user123', 'success');
        setTimeout(clearMessage, 5000);
    }, 1000);
});

// Handle Enter key press
document.addEventListener('keypress', function(e) {
    if (e.key === 'Enter') {
        loginForm.dispatchEvent(new Event('submit'));
    }
});