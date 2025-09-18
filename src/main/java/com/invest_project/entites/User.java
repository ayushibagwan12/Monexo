package com.invest_project.entites;

import com.invest_project.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Integer userId;
    @NotNull(message = "Username is required")
    @Size(min = 3, max = 20)
    private String username;


    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@gmail\\.com$",
            message = "Email must be a valid Gmail address (ending with @gmail.com)"
    )

    @Column(unique = true, nullable = false)
    private String email;
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must be exactly 10 digits"
    )
    private String phoneNumber;
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$",
            message = "Password must be at least 8 characters long and include 1 uppercase, 1 lowercase, 1 digit, and 1 special character"
    )
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;

    private String createdBy;
    @CreationTimestamp
    private LocalDateTime createdDate;

    @UpdateTimestamp
    private LocalDateTime updatedDate;

    private String updatedBy;
    @Pattern(
            regexp = "ACTIVE|INACTIVE",
            message = "Status must be either ACTIVE or INACTIVE"
    )
    private String status;

    private String address;





}