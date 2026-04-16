package com.bookStore.Controller;

import com.bookStore.Model.userModel;
import com.bookStore.Service.userServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
@Controller

public class userController {

    @Autowired
    private userServices userService;
//
//    // Get all users
//    @GetMapping
//    public ResponseEntity<List<userModel>> getAllUsers() {
//        List<userModel> users = userService.getAllUsers();
//        return new ResponseEntity<>(users, HttpStatus.OK);
//    }

    // Get user by ID
    @GetMapping("/{id}")
    public ResponseEntity<userModel> getUserById(@PathVariable Long id) {
        Optional<userModel> user = userService.getUserById(id);
        return user.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    // Create a new user
    @PostMapping
    public ResponseEntity<userModel> createUser(@RequestBody userModel user) {
        userModel savedUser = userService.saveUser(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("user", new userModel());
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute userModel user, Model model) {
        if (userService.login(user.getEmail(), user.getPassword())) {
            return "redirect:/customers";
        }
        model.addAttribute("error", "Invalid credentials");
        return "login";
    }

    @GetMapping("/signup")
    public String showSignupPage(Model model) {
        model.addAttribute("user", new userModel());
        return "signup";
    }

    // Signup endpoint with image upload
    @PostMapping("/signup")
    public String signup(@ModelAttribute userModel user,
                         @RequestParam("file") MultipartFile file,
                         Model model) {
        try {
            if (!user.getPassword().equals(user.getConfirmPassword())) {
                model.addAttribute("error", "Passwords do not match");
                return "signup";
            }
            if (userService.alreadyHaveAccount(user.getEmail())) {
                model.addAttribute("error", "Email already registered");
                return "signup";
            }
            if (!file.isEmpty()) {
                user.setProfile("data:" + file.getContentType() + ";base64," +
                        Base64.getEncoder().encodeToString(file.getBytes()));
            }

            userService.saveUser(user);
            return "redirect:/login";
        } catch (IOException e) {
            model.addAttribute("error", "Error processing image");
            return "signup";
        }
    }

    @GetMapping("/Forgot_Password")
    public String showForgotPasswordPage(Model model) {
        model.addAttribute("user", new userModel());
        return "Forgot_Password";
    }

    @PostMapping("/Forgot_Password")
    public String resetPassword(@ModelAttribute userModel user,
                                @RequestParam String newPassword,
                                @RequestParam String confirmPassword,
                                Model model) {
        try {
            userService.resetPassword(user.getEmail(), newPassword, confirmPassword);
            return "redirect:/login";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "Forgot_Password";
        }
    }

    // Update user
    @PutMapping("/{id}")
    public ResponseEntity<userModel> updateUser(@PathVariable Long id, @RequestBody userModel user) {
        Optional<userModel> existingUser = userService.getUserById(id);
        if (existingUser.isPresent()) {
            user.setUserId(id);
            userModel updated = userService.updateUser(user);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete user
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        Optional<userModel> user = userService.getUserById(id);
        if (user.isPresent()) {
            userService.deleteUser(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

//    // Login endpoint
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
//        String email = credentials.get("email");
//        String password = credentials.get("password");
//
//        if (userService.login(email, password)) {
//            Optional<userModel> user = userService.getUserByEmail(email);
//            return user.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
//                    .orElseGet(() -> new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR));
//        } else {
//            return new ResponseEntity<>("Invalid credentials", HttpStatus.UNAUTHORIZED);
//        }
//    }

//    // Signup endpoint
//    @PostMapping("/signup")
//    public ResponseEntity<?> signup(@RequestBody userModel user) {
//        if (userService.alreadyHaveAccount(user.getEmail())) {
//            return new ResponseEntity<>("Email already registered", HttpStatus.CONFLICT);
//        }
//
//        userModel savedUser = userService.saveUser(user);
//        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
//    }

    // Upload profile image
    @PostMapping("/{id}/profile")
    public ResponseEntity<userModel> uploadProfileImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        Optional<userModel> existingUser = userService.getUserById(id);
        if (existingUser.isPresent()) {
            try {
                userModel user = existingUser.get();
                String base64Image = Base64.getEncoder().encodeToString(file.getBytes());
                user.setProfile("data:" + file.getContentType() + ";base64," + base64Image);// Update the user's profile image
                userModel updated = userService.updateUser(user);
                return new ResponseEntity<>(updated, HttpStatus.OK);
            } catch (IOException e) {
                return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    // Get all usr
    @GetMapping
    public ResponseEntity<List<userModel>> getAllUsers() {
        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<userModel> getUserById(@PathVariable Long id) {
//        Optional<userModel> user = userService.getUserById(id);
//        return user.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
//                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
//    }
//
//    @PostMapping("/signup-with-image")
//    public ResponseEntity<?> signupWithImage(
//            @RequestParam("userName") String userName,
//            @RequestParam("email") String email,
//            @RequestParam("password") String password,
//            @RequestParam("confirmPassword") String confirmPassword,
//            @RequestParam("file") MultipartFile file) {
//        try {
//            if (!password.equals(confirmPassword)) {
//                return new ResponseEntity<>("Passwords do not match", HttpStatus.BAD_REQUEST);
//            }
//            if (userService.alreadyHaveAccount(email)) {
//                return new ResponseEntity<>("Email already registered", HttpStatus.CONFLICT);
//            }
//
//            userModel user = userModel.builder()
//                    .userName(userName)
//                    .email(email)
//                    .password(password)
//                    .confirmPassword(confirmPassword)
//                    .profile("data:" + file.getContentType() + ";base64," +
//                            Base64.getEncoder().encodeToString(file.getBytes()))
//                    .build();
//
//            userModel savedUser = userService.saveUser(user);
//            return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
//        } catch (IOException e) {
//            return new ResponseEntity<>("Error processing image", HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//
//    @PostMapping("/login")
//    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> credentials) {
//        String email = credentials.get("email");
//        String password = credentials.get("password");
//        if (userService.login(email, password)) {
//            Optional<userModel> user = userService.getUserByEmail(email);
//            return user.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
//                    .orElseGet(() -> new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR));
//        }
//        return new ResponseEntity<>("Invalid credentials", HttpStatus.UNAUTHORIZED);
//    }
//
//    @PostMapping("/forgot-password")
//    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> resetData) {
//        try {
//            String email = resetData.get("email");
//            String newPassword = resetData.get("newPassword");
//            String confirmPassword = resetData.get("confirmPassword");
//            userModel updatedUser = userService.resetPassword(email, newPassword, confirmPassword);
//            return new ResponseEntity<>(updatedUser, HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
//        }
//    }
}