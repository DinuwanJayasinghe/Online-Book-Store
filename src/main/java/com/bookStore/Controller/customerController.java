package com.bookStore.Controller;

import com.bookStore.Model.customerModel;
import com.bookStore.Service.customerServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
@CrossOrigin(origins = "*")
public class customerController {

    private final customerServices customerService;

    public customerController(customerServices customerService) {
        this.customerService = customerService;
    }

    // Get all customers
    @GetMapping
    public ResponseEntity<ResponseEntity<Iterable<customerModel>>> getAllCustomers() {
        return new ResponseEntity<>(customerService.getAllCustomers(), HttpStatus.OK);
    }

    // Get customer by ID
    @GetMapping("/{id}")
    public ResponseEntity<customerModel> getCustomerById(@PathVariable Long id) {
        customerModel customer = customerService.getCustomer(id);
        if (customer != null) {
            return new ResponseEntity<>(customer, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Create a new customer
    @PostMapping
    public ResponseEntity<customerModel> createCustomer(@RequestBody customerModel customer) {
        customerModel savedCustomer = customerService.saveCustomer(customer);
        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    // Create customer from user
    @PostMapping("/from-user")
    public ResponseEntity<customerModel> createCustomerFromUser(
            @RequestParam String userId,
            @RequestParam String bookCount,
            @RequestParam String bookID,
            @RequestParam String status) {
        try {
            customerModel customer = customerService.createCustomerFromUser(userId, bookCount, bookID, status);
            return new ResponseEntity<>(customer, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Update customer
    @PutMapping("/{id}")
    public ResponseEntity<customerModel> updateCustomer(@PathVariable Long id, @RequestBody customerModel customer) {
        customerModel existingCustomer = customerService.getCustomer(id);
        if (existingCustomer != null) {
            customer.setCustomerId(id);
            customerModel updated = customerService.updateCustomer(customer);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete customer
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        customerModel customer = customerService.getCustomer(id);
        if (customer != null) {
            customerService.deleteCustomer(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}