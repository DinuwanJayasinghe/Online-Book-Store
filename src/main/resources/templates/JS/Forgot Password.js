
//Tostbox message allert fixing.

let toastBox = document.getElementById("toastBox");

/*Messages are display from toastBox*/

document.getElementById("changePasswordForm").addEventListener("submit", function(e){
    e.preventDefault();

    let oldPassword = document.getElementById("oldPassword").value;
    let newPassword = document.getElementById("newPassword").value;
    let confirmPassword = document.getElementById("confirmPassword").value;

    if(newPassword === confirmPassword){
        showToast(successMsg);
    }else{
        showToast(invalidMsg);
    }
});
// Messages
let successMsg = "Password changed successfully.";
let invalidMsg = "New password and confirm password should be same.";
let errorMsg = "Error! Please try again.";
let invalidMsg = "Invalid password. Please try again.";

// Password strength checker.Function to show toast message.
function showToast(msg){
    let toast = document.createElement("div");
    toast.classList.add("toast");
    toast.innerHTML = msg;
    toastBox.appendChild(toast);

    if(msg.includes("error")){
        toast.classList.add("error");
    }

    if (msg.includes("invalid")){
        toast.classList.add("invalid");
    }

    setTimeout(() => {

        toast.remove();

    },6000);
}
//Tostbox message allert fixing.


//Password strength checker.

let passwordMeter = document.getElementById("passwordMeter");

passwordInput.addEventListener("input", function(){
    let password = passwordInput.value;
    let strength = checkPasswordStrength(password);

    passwordMeter.style.width = strength + "%";
});

function checkPasswordStrength(password){
    let strength = 0;
    if(password.match(/[a-z]+/)){
        strength += 8;
    }
    if(password.match(/[A-Z]+/)){
        strength += 8;

        if(password.match(/[0-9]+/)){
            strength += 8;
        }
        if(password.match(/[$@#&!]+/)){
            strength += 8;
        }
    }
}
//Password strength checker.

let passwordInput = document.getElementById("newPassword");
let confirmPasswordInput = document.getElementById("confirmPassword");

passwordInput.addEventListener("input", function(){
    let password = passwordInput.value;
    let strength = checkPasswordStrength(password);

    passwordMeter.style.width = strength + "%";
    if(strength < 20){
        confirmPasswordInput.setAttribute("disabled", "disabled");
    } else {
        confirmPasswordInput.removeAttribute("disabled");
    }
    if(password === confirmPasswordInput.value){
        confirmPasswordInput.style.border = "2px solid green";
    }
})

//Password strength checker.
confirmPasswordInput.addEventListener("input", function(){
    if(passwordInput.value === confirmPasswordInput.value){
        confirmPasswordInput.style.border = "2px solid green";
    } else {
        confirmPasswordInput.style.border = "2px solid red";
    }if(passwordInput.value === ""){
        confirmPasswordInput.style.border = "2px solid red";
    }
    if(confirmPasswordInput.value === ""){
        confirmPasswordInput.style.border = "2px solid red";
    }
    if(passwordInput.value === "" && confirmPasswordInput.value === ""){
        confirmPasswordInput.style.border = "2px solid red";
    }
    if(passwordInput.value.match(/[a-z]+/) && passwordInput.value.match(/[A-Z]+/) && passwordInput.value.match(/[0-9]+/) && passwordInput.value.match(/[$@#&!]+/) && confirmPasswordInput.value === passwordInput.value){
        confirmPasswordInput.removeAttribute("disabled");
    } else {
        confirmPasswordInput.setAttribute("disabled", "disabled");
    }
})