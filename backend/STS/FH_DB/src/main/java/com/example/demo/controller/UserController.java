package com.example.demo.controller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import com.example.demo.beans.User;
import com.example.demo.service.UserService;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    UserService userService;
    
    @Autowired
    JavaMailSender emailSender;

    public String Email = null;
    public String OTP = null;
    public String LOTP = null;
    public LocalDateTime otpCreationTime;
    public LocalDateTime lotpCreationTime;
    
    @GetMapping("/getallusers")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/getusers/{id}")
    public User getUser(@PathVariable("id") Integer id) {
        return userService.getUser(id);
    }

    @PostMapping("/addUser")
    public ResponseEntity<?> addUser(@RequestParam("db_image") MultipartFile photo,
            @RequestParam("db_name") String name, @RequestParam("db_email") String email,
            @RequestParam("db_phnumber") Long phnumber, @RequestParam("db_password") String password,
            @RequestParam("chkterms") Boolean chkterms) {
        // Check if user with the same email already exists
        if (userService.existsByEmail(email)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("User with this email already exists");
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPhoneNumber(phnumber);
        user.setPassword(password); // No encoding here

        try {
            user.setPhoto(photo.getBytes());
        } catch (IOException e) {
            // Handle the exception appropriately
            e.printStackTrace();
        }
        // You might want to handle the chkterms field as needed
        return ResponseEntity.ok(userService.addUser(user));
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User loginUser) {
        // Retrieve user from the database based on email
        User user = userService.getUserByEmail(loginUser.getEmail());
        if (user != null && user.getPassword().equals(loginUser.getPassword())) {
            // Generate and send OTP to user's email
            Email = loginUser.getEmail();
            sendLoginOtp(Email);
            return ResponseEntity.ok().build(); // Login successful, OTP sent
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }
    }

    @PostMapping("/verifyloginotp/{otp}")
    public ResponseEntity<?> verifyLOtp(@PathVariable("otp") String otpString) {
        try {
            // Check if OTP matches and is within the time limit
            if (otpString.equals(LOTP) && lotpCreationTime != null && lotpCreationTime.plusMinutes(10).isAfter(LocalDateTime.now())) {
                LOTP = null; // Remove OTP value after successful verification
                
                // Get user data by email
                User user = userService.getUserByEmail(Email);
                
                // If user data is found, return it
                if (user != null) {
                    return ResponseEntity.ok(user);
                } else {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
                }
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid OTP");
            }
        } catch (Exception e) {
            // Log and handle other exceptions
        	e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error verifying OTP");
        }
    }

    // Method to send OTP to user's email
    public void sendLoginOtp(String email) {
        // Generate a random 6-digit OTP
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);

        // Store OTP and its creation time
        LOTP = String.valueOf(otp);
        lotpCreationTime = LocalDateTime.now();

        // Construct and send email with OTP
        MimeMessage message = emailSender.createMimeMessage();
        MimeMessageHelper helper = null;
        try {
        	
        	helper = new MimeMessageHelper(message, true);
            helper.setTo(email);
            helper.setSubject("Your OTP for Login");

            // Set HTML content with OTP
            String htmlContent = "<html><body>"
                    + "<p>Please enter the below OTP in your webpage to login</p>"
                    + "<p>Hi,</p>"
                    + "<p>Greetings!</p>"
                    + "<p>We are sharing a verification code to login your account. The code is usable only for 10 minutes.</p>"
                    + "<p>Your OTP: " + otp + "</p>"
                    + "<p>Best Regards,</p>"
                    + "<p>Team FASHIONISTA'S HAVEN</p>"
                    + "<img width='90' height='40' src=\"https://drive.google.com/uc?export=download&id=1wdLJf1J3yIyNC_TXfMPHq4EkIuR-AljL\" />"
                    + "</body></html>";

            // Set HTML content and send email
            helper.setText(htmlContent, true);
            emailSender.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
            // Handle email sending failure
        }
    }
   
    @PostMapping("/updateUser/{id}")
    public ResponseEntity<?> updateUser(@PathVariable("id") Integer id,
            @RequestParam(value = "db_image", required = false) MultipartFile photo,
            @RequestParam(value = "db_name", required = false) String name,
            @RequestParam(value = "db_email", required = false) String email,
            @RequestParam(value = "db_phnumber", required = false) Long phnumber,
            @RequestParam(value = "db_password", required = false) String password) {
        // Check if the user exists
        User existingUser = userService.getUser(id);
        if (existingUser == null) {
            return ResponseEntity.notFound().build();
        }

        // Update user fields if provided
        if (name != null) {
            existingUser.setName(name);
        }
        if (email != null) {
            existingUser.setEmail(email);
        }
        if (phnumber != null) {
            existingUser.setPhoneNumber(phnumber);
        }
        if (password != null) {
            existingUser.setPassword(password);
        }
        if (photo != null) {
            try {
                existingUser.setPhoto(photo.getBytes());
            } catch (IOException e) {
                // Handle the exception appropriately
                e.printStackTrace();
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating user photo");
            }
        }

        // Save the updated user
        User updatedUser = userService.updateUser(existingUser);
        return ResponseEntity.ok(updatedUser);
    }

    @GetMapping("/getuserbyemail/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable("email") String email) {
        User user = userService.getUserByEmail(email);
        if (user != null) {
            sendOtp(email);
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    
    
    public ResponseEntity<?> sendOtp(@PathVariable String email) {
        // Generate a random 6-digit OTP
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);

        OTP = String.valueOf(otp);
        otpCreationTime = LocalDateTime.now();

        // Create the email message
        MimeMessage message = emailSender.createMimeMessage();
        MimeMessageHelper helper = null;
        try {
            helper = new MimeMessageHelper(message, true);

            helper.setTo(email);
            helper.setSubject("Your OTP for verification");

            // Set the HTML content with the image tag
            String htmlContent = "<html><body>"
                    + "<p>Please enter the below OTP in your webpage to reset your password</p>"
                    + "<p>Hi,</p>"
                    + "<p>Greetings!</p>"
                    + "<p>We are sharing a verification code to reset your account's password. The code is usable only for 10 minutes.</p>"
                    + "<p>Once you have verified the code, you'll be prompted to set a new password immediately. This is to ensure that only you have access to your account.</p>"
                    + "<p>Your OTP: " + otp + "</p>"
                    + "<p>Best Regards,</p>"
                    + "<p>Team FASHIONISTA'S HAVEN</p>"
                    + "<img width='90' height='40' src=\"https://drive.google.com/uc?export=download&id=1wdLJf1J3yIyNC_TXfMPHq4EkIuR-AljL\" />"
                    + "</body></html>";

            // Set the HTML content and the image attachment
            helper.setText(htmlContent, true);
            

            // Send the email
            emailSender.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Failed to send OTP");
        }

        return ResponseEntity.ok("OTP sent successfully");
    }


    @PostMapping("/verifyotp/{otp}")
    public ResponseEntity<?> verifyOtp(@PathVariable("otp") Integer otpString) {
        try {
            // Convert OTP string to integer
            String otp = String.valueOf(otpString);

            // Check if OTP matches and is within the time limit
            if (otp.equals(OTP) && otpCreationTime != null && otpCreationTime.plusMinutes(10).isAfter(LocalDateTime.now())) {
                OTP = null; // Remove OTP value
                return ResponseEntity.ok("OTP verified successfully");
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid OTP");
            }
        } catch (NumberFormatException e) {
            // Handle case where OTP string cannot be converted to integer
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid OTP format");
        }
    }
    
    

    @PostMapping("/resetpassword/{email}/{newPassword}")
    public ResponseEntity<?> resetPassword(@PathVariable("email") String email, @PathVariable("newPassword") String newPassword) {
        boolean isPasswordReset = userService.resetPassword(email, newPassword);
        if (isPasswordReset) {
            try {
                // Create a MimeMessage
                MimeMessage message = emailSender.createMimeMessage();

                // Enable the multipart flag
                MimeMessageHelper helper = new MimeMessageHelper(message, MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED, StandardCharsets.UTF_8.name());

                // Create the HTML content
                String htmlContent = "<html><body>" +
                        "<h2>Password Updated Successfully !!</h2>" +
                        "<p>Please enter the new password to login.</p>" +
                        "<br/><br/><br/><br/>" +
                        "<p>Best Regards,<br/>Team FASHIONISTA'S HAVEN</p>" +
                        "<img width='90' height='40' src='https://drive.google.com/uc?export=download&id=1wdLJf1J3yIyNC_TXfMPHq4EkIuR-AljL'/>"+
                        "</body></html>";

                // Set the HTML content of the email
                helper.setText(htmlContent, true);


                // Set the recipients and subject
                helper.setTo(email);
                helper.setSubject("Password Updated Successfully !!");

                // Send the email
                emailSender.send(message);

                return ResponseEntity.ok("Password reset successfully");
            } catch (MessagingException e) {
                e.printStackTrace();
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to reset password");
            }
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to reset password");
        }
    }
    
    @GetMapping("/admingetuserbyemail/{email}")
    public User getadminUserByEmail(@PathVariable("email") String email) {
     
    	return userService.getUserByEmail(email);
       
    }
}
