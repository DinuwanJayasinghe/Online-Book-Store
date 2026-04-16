package com.bookStore.Service;

import com.bookStore.Model.bookModel;
import com.bookStore.Model.customerModel;
import com.bookStore.Model.userModel;
import com.bookStore.Repositry.customerRepo;
import com.bookStore.Repositry.userRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;

import java.awt.*;
import java.util.Optional;

@Service
@Transactional
public class customerServices {

    @Autowired
    private customerRepo customerrepository;

    @Autowired
    private userRepo userrepository; //userRepo class ekata access karai

    @Autowired
    private autoIncrimentGenaratorService autoIncrimentGenaratorService; //autoIncrimentGenaratorService class ekata access karai


    // Create customer from user data
    public customerModel createCustomerFromUser(String userId, String bookCount, String bookID, String status) {
        // Find user by userId - converting to long since userId is long in userModel
        Optional<userModel> userOptional = userrepository.findById(Long.parseLong(userId));

        if (!userOptional.isPresent()) {
            throw new RuntimeException("User not found with ID: " + userId);
        }

        userModel user = userOptional.get();

        // Create a new customer and copy information from user
        customerModel customer = new customerModel();

        // Generate customer ID using auto increment service
        customer.setCustomerId(autoIncrimentGenaratorService.getNextSequence(customerModel.SEQUENCE_NAME));

        // Copy user information to customer
        customer.setCustomerName(user.getUserName());
        customer.setEmail(user.getEmail());
        customer.setProfile(user.getProfile()); // Copy profile image from user
        customer.setUserId(String.valueOf(user.getUserId()));

        // Set additional customer-specific information
        customer.setBookCount(bookCount);
        customer.setBookID(bookID);
        customer.setStatus(status);

        // Save and return the new customer
        return customerrepository.save(customer);
    }

    // Save customer method with required fixes
    public customerModel saveCustomer(customerModel customer) {
        customer.setCustomerId(autoIncrimentGenaratorService.getNextSequence(customerModel.SEQUENCE_NAME));
        customerrepository.save(customer);
        System.out.println("Customer saved successfully with customerId: " + customer.getCustomerId());
        return customer;
    }

    // Get customer method with proper type handling
    public customerModel getCustomer(long customerId) {
        return customerrepository.findById(String.valueOf(Long.valueOf(String.valueOf(customerId)))).orElse(null);
    }

    // Delete customer method with proper type handling
    public void deleteCustomer(long customerId) {
        customerrepository.deleteById(String.valueOf(Long.valueOf(String.valueOf(customerId))));
        System.out.println("Customer deleted successfully with customerId: " + customerId);
    }

    // Update customer method
    public customerModel updateCustomer(customerModel customer) {
        // If you want to ensure user data is synchronized when updating a customer
        if (customer.getUserId() != null) {
            Optional<userModel> userOptional = userrepository.findById(Long.parseLong(customer.getUserId()));
            if (userOptional.isPresent()) {
                userModel user = userOptional.get();
                // Synchronize user data if needed
                customer.setCustomerName(user.getUserName());
                customer.setEmail(user.getEmail());
                customer.setProfile(user.getProfile());
            }
        }

        customerrepository.save(customer);
        System.out.println("Customer updated successfully with customerId: " + customer.getCustomerId());
        return customer;
    }

  // Get all customers method
//    public Iterable<customerModel> getAllCustomers() {
//        System.out.println("All customers retrieved successfully");
//        return customerrepository.findAll();
//    }

    //display the user profile picture at the user document and that profile picture wil store in the profile field of the customer document
    public String getUserProfilePicture(String userId) {
        Optional<userModel> userOptional = userrepository.findById(Long.parseLong(userId));
        if (userOptional.isPresent()) {
            return userOptional.get().getProfile();
        } else {
            throw new RuntimeException("User not found with ID: " + userId);
        }
    }

    // Sync customer data from user method
    public customerModel syncCustomerDataFromUser(customerModel customer) {
        Optional<userModel> userOptional = userrepository.findById(Long.parseLong(customer.getUserId()));
        if (userOptional.isPresent()) {
            userModel user = userOptional.get();
            // Synchronize user data if needed
            customer.setCustomerName(user.getUserName());
            customer.setEmail(user.getEmail());
            customer.setProfile(user.getProfile());
        }
        customerrepository.save(customer);
        System.out.println("Customer data synchronized successfully with customerId: " + customer.getCustomerId());
        return customer;
    }

    // Sync customer data from user method
    public customerModel syncCustomerDataFromUser(String customerId) {
        Optional<customerModel> customerOptional = customerrepository.findById(String.valueOf(Long.valueOf(String.valueOf(customerId))));
        if (customerOptional.isPresent()) {
            customerModel customer = customerOptional.get();
            Optional<userModel> userOptional = userrepository.findById(Long.parseLong(customer.getUserId()));
            if (userOptional.isPresent()) {
                userModel user = userOptional.get();
                // Synchronize user data if needed
                customer.setCustomerName(user.getUserName());
                customer.setEmail(user.getEmail());
                customer.setProfile(user.getProfile());
            }
            customerrepository.save(customer);
            System.out.println("Customer data synchronized successfully with customerId: " + customer.getCustomerId());
            return customer;
        } else {
            throw new RuntimeException("Customer not found with ID: " + customerId);
        }
    }

    // Create customer from user and book data
    public void createCustomerFromUser(userModel user, bookModel book) {
        customerModel customer = customerModel.builder()
                .customerId(Long.parseLong(String.valueOf(user.getUserId()))) // Assuming userId is a long
                .customerName(user.getUserName())
                .email(user.getEmail())
                .bookCount("0")
                .bookID(String.valueOf(Long.parseLong(String.valueOf(book.getBookID())))) // Assuming bookID is a long
                .status("Active")
                .build();
        customerrepository.save(customer);
    }

    // Sync customer data from user
    public void syncCustomerFromUser(userModel user) {
        customerrepository.findByEmail(user.getEmail()).ifPresent(customer -> {
            customer.setCustomerName(user.getUserName());
            customer.setEmail(user.getEmail());
            customer.setProfile(user.getProfile());
            customerrepository.save(customer);
        });
    }

    //search customer by customerID
    public Optional<customerModel> searchCustomerByCustomerId(long customerId) {
        return customerrepository.findById(String.valueOf(customerId));
    }

    //search customer by email
    public Optional<customerModel> searchCustomerByEmail(String email) {
        return customerrepository.findByEmail(email);
    }

    //search customer by bookID
    public Optional<customerModel> searchCustomerByBookId(long bookId) {
        return customerrepository.findByBookID(String.valueOf(bookId));
    }

    //get all customers
    @GetMapping
    public ResponseEntity<Iterable<customerModel>> getAllCustomers() {
        System.out.println("All customers retrieved successfully");
        return new ResponseEntity<>(customerrepository.findAll(), HttpStatus.OK);

    }
}

