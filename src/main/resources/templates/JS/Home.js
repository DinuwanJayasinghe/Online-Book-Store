// This is the main JavaScript file for the application.
//The timer to auto changes the images every 5 seconds using the carousel function
let myIndex = 0;
carousel();

function carousel() {
    let i;
    const x = document.getElementsByClassName("mySlides");
    for (i = 0; i < x.length; i++) {
        x[i].style.display = "none";
    }
    myIndex++;
    if (myIndex > x.length) {
        myIndex = 1
    }
    x[myIndex - 1].style.display = "block";
    setTimeout(carousel, 5000);
}

//This function is used to scroll to the top of the page when the user clicks the button
function topFunction() {
    window.scrollTo({
        top: document.body.scrollHeight,
        behavior:'smooth'
    });
}