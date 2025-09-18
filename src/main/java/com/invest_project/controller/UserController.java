package com.invest_project.controller;

import com.invest_project.dto.*;
import com.invest_project.entites.Account;
import com.invest_project.entites.Nominee;
import com.invest_project.entites.User;
import com.invest_project.security.JwtHelper;
import com.invest_project.services.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private OtpService otpService;



    @Autowired
    private JwtHelper jwtHelper;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private AccountService accountService;
    @Autowired
    private NomineeService nomineeService;

    // 1. Register API
    @PostMapping("/signup")
    public ResponseEntity<User> registerUser(@Valid @RequestBody User user) {
        User savedUser = userService.addUser(user);
        return ResponseEntity.ok(savedUser);
    }

    // 2. Login API
    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequest loginRequest) {
        Optional<User> userOtp = userService.findByEmail(loginRequest.getEmail());

        if (userOtp.isEmpty() || !userService.checkPassword(userOtp.get(), loginRequest.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        return ResponseEntity.ok("Login successful. Now generate OTP.");
    }

    @PostMapping("/generateOtp")
    public ResponseEntity<String> generateOtp(@Valid@RequestBody EmailRequest request) {
        String otp = otpService.generateOtp(request.getEmail());
        emailService.sendEmail(request.getEmail(), otp);
        return ResponseEntity.ok("OTP sent successfully to " + request.getEmail());
    }

    // 4. Validate OTP API
    @PostMapping("/validateOtp")
    public ResponseEntity<String> validateOtp(@Valid @RequestBody OtpRequest request) {
        boolean valid = otpService.validateOtp(request.getEmail(), request.getOtp());
        if (!valid) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid or expired OTP");
        }
        return ResponseEntity.ok("OTP validated successfully. Now you can generate JWT token.");
    }
    @PostMapping("/generateToken")
    public ResponseEntity<JwtResponse> generateToken(@RequestParam String email) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(email);

        String token = jwtHelper.generateToken(userDetails.getUsername());

        JwtResponse response = new JwtResponse(token, userDetails.getUsername());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/addAccount/{userId}")
    public ResponseEntity<String> addAccount(
            @PathVariable Integer userId,
            @Valid @RequestBody Account account
    ) {
        User user = (User) userService.findById(userId);
        if (user == null) {
            return ResponseEntity.badRequest().body("User not found");
        }
        account.setUser(user);
        accountService.addAccount(account);

        return ResponseEntity.ok("Account details saved successfully");
    }
    @PostMapping("/addNominee/{userId}")
    public ResponseEntity<String> addNominee(@PathVariable Integer userId, @Valid @RequestBody Nominee nominee) {
        User user = (User) userService.findById(userId);
        if (user == null) {
            return ResponseEntity.badRequest().body("User not found");
        }
        nominee.setUser(user);
        nomineeService.addNominee(nominee);
        return ResponseEntity.ok("Nominee details saved successfully");

    }





}
