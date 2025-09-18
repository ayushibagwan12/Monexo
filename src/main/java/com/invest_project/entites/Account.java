package com.invest_project.entites;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer accountNumber;
    @NotBlank(message = "Password is required")
    @Size(min = 4, message = "Password must be at least 4 characters long")
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[!@#$%^&*()_+=-]).{4,}$",
            message = "Password must contain at least 1 digit, 1 special character, and be 4+ characters long"
    )
    private String password;

    @NotBlank(message = "Account holder name is required")
    private String accountHolderName;
    private String accountType;
    @Min(value = 0, message = "Account balance cannot be negative")

    private Long accountBalance;
    private LocalDateTime createdDate;
    private LocalDateTime lastUpdatedDate;

    @ManyToOne
    @JoinColumn(name = "userId")
    private User user;


}
