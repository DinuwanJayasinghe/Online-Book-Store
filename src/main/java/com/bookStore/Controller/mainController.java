package com.bookStore.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@CrossOrigin // This is used to handle the request from a different origin.
@Controller // This means that this class is a Controller
@RequestMapping("/api/bookstore") //


public class mainController {    // This means that this class will handle the requests for the URL "/api/bookstore"
    // The base URL is set to /api/bookstore
    // This is used to handle the requests for the HTML files
    // The HTML files are stored in the resources/templates directory
    // The HTML files are used to render the views
    // The HTML files are used to display the data to the user

    @GetMapping("/Home") // This means that this method will handle the GET request for the URL "/"
    public String Home() { // HTML file name is Home.html give the method name
        return "Home"; //  HTML file will be returned from this method
    }
    @GetMapping("/adminDashboard") // This means that this method will handle the GET request for the URL "/about"
    public String adminDashboard() { // HTML file name is register book.html give the method name
        return "adminDashboard"; //  HTML file will be returned from this method
    }
    @GetMapping("/Login") // This means that this method will handle the GET request for the URL "/contact"
    public String Login() { // HTML file name is contact Login.html give the method name
        return "Login"; //  HTML file will be returned from this method
    }
    @GetMapping("/forgotPassword") // This means that this method will handle the GET request for the URL "/register"
    public String forgotPassword() { // HTML file name is forgotPassword.html give the method name
        return "Forgot_Password"; //  HTML file will be returned from this method
    }
    @GetMapping("/createAccount") // This means that this method will handle the GET request for the URL "/registerBook"
    public String createAccount() { // HTML file name is sign ij book.html give the method name
        return "Sign_up"; //  HTML file will be returned from this method
    }
    @GetMapping("/About") // This means that this method will handle the GET request for the URL "/viewBooks"
    public String about() { // HTML file name is About.html give the method name
        return "About"; //  HTML file will be returned from this method
    }
    @GetMapping("/contactUs") // This means that this method will handle the GET request for the URL "/viewBooks"
    public String contactUs() { // HTML file name is Contact Us.html give the method name
        return "Contact Us"; //  HTML file will be returned from this method
    }
    @GetMapping("/Library") // This means that this method will handle the GET request for the URL "/viewBooks"
    public String Library() { // HTML file name is library.html give the method name
        return "Library"; //  HTML file will be returned from this method
    }
    @GetMapping("/adminLogin") // This means that this method will handle the GET request for the URL "/viewBooks"
    public String adminLogin() { // HTML file name is adminLogin.html give the method name
        return "Admin_Login"; //  HTML file will be returned from this method
    }
    @GetMapping("/Customers") // This means that this method will handle the GET request for the URL "/viewBooks"
    public String Customers() { // HTML file name is Customers.html give the method name
        return "Customers"; //  HTML file will be returned from this method
    }
    @PostMapping("/editCustomer")// This means that this method will handle the POST request for the URL "/viewBooks"
    public String editCustomer() { // HTML file name is editCustomer.html give the method name
        return "editCustomer"; //  HTML file will be returned from this method
    }
}