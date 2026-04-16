// Contact Us.js is a JavaScript file that handles the functionality of the Contact Us page.
// This function is called when the user submits the contact form.
function submitContactForm() {
    // Get the values of the form fields
    var name = document.getElementById("name").value;
    var email = document.getElementById("email").value;
    var message = document.getElementById("message").value;

    // Validate the form fields
    if (name === "" || email === "" || message === "") {
        alert("Please fill in all fields.");
        return false;
    }else if (!validateEmail(email)) {
        alert("Please enter a valid email address.");
        return false;
    }

    // If the form is valid, submit it to the server
    var xhr = new XMLHttpRequest();
    xhr.open("POST", "submit-contact-form", true);
    xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4 && xhr.status === 200) {
            alert("Thank you for contacting us. We will get back to you as soon as possible.");
        }
    };
    xhr.send("name=" + name + "&email=" + email + "&message=" + message);

    return false;
}
