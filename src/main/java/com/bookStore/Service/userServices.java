package com.bookStore.Service;

import com.bookStore.Model.userModel;
import com.bookStore.Repositry.userRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class userServices {

    @Autowired
    private userRepo userrepo; //Dependency injection ekak kiyala declare karanna ona

    @Autowired
    private customerServices customerService; //customerServices class ekata access karai

    @Autowired
    private autoIncrimentGenaratorService autoIncrimentGenaratorService; //autoIncrimentGenaratorService class ekata access karai

    // Update user method - also handles profile image updates
    public userModel updateUser(userModel user) {
        // If the user already exists, we need to manage profile image properly
        Optional<userModel> existingUserOpt = userrepo.findById(user.getUserId());

        if (existingUserOpt.isPresent()) {
            userModel existingUser = existingUserOpt.get();

            // If no new profile image was provided, keep the existing one
            if (user.getProfile() == null || user.getProfile().isEmpty()) {
                user.setProfile(existingUser.getProfile());

            }else{
                // If a new profile image was provided, update it
                existingUser.setProfile(user.getProfile());
                user = existingUser;
            }
            // Otherwise, the new profile image in user.profile will be saved
        }
        return userrepo.save(user);
    }

    // Get all users method
    public List<userModel> getAllUsers() {
        return userrepo.findAll();
    }

    // Get user by ID method
    public Optional<userModel> getUserById(Long userId) {
        return userrepo.findById(userId);
    }

    // Get user by email method
    public Optional<userModel> getUserByEmail(String email) {
         return userrepo.findByEmail(email);
    }

    // Save new user method
    public userModel saveUser(userModel user) {
        user.setUserId(autoIncrimentGenaratorService.getNextSequence(userModel.SEQUENCE_NAME));
        userModel savedUser = userrepo.save(user);
        customerService.createCustomerFromUser(savedUser, null);
        return savedUser;
    }

    // Update existing user method
    public userModel updateExistingUser(userModel user) {
        return userrepo.save(user);
    }

    // Delete user method
    public void deleteUser(Long id) {
        userrepo.deleteById(id);
    }

    // Login method
    public boolean login(String email, String password) {
        Optional<userModel> user = userrepo.findByEmail(email);
        return user.isPresent() && user.get().getPassword().equals(password);
    }

    // Check if the user already has an account
    public boolean alreadyHaveAccount(String email) {
        return userrepo.findByEmail(email).isPresent();
    }

    // Upload profile image method
    public userModel uploadProfileImage(Long userId, String profileImage) {
        Optional<userModel> userOpt = userrepo.findById(userId);
        if (userOpt.isPresent()) {
            userModel user = userOpt.get();
            user.setProfile(profileImage);
            return userrepo.save(user);
        }
        throw new RuntimeException("User not found");
    }

    // Reset password method
    public userModel resetPassword(String email, String newPassword, String confirmPassword) {
        Optional<userModel> userOpt = userrepo.findByEmail(email);
        if (userOpt.isPresent() && newPassword.equals(confirmPassword)) {
            userModel user = userOpt.get();
            user.setPassword(newPassword);
            user.setConfirmPassword(newPassword);
            userModel updatedUser = userrepo.save(user);
            customerService.syncCustomerFromUser(updatedUser);
            return updatedUser;
        }
        throw new RuntimeException("User not found or passwords don't match");
    }
}