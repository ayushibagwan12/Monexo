package com.invest_project.entites;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Nominee {
    @Id

    @GeneratedValue(strategy = GenerationType.AUTO)
    @Digits(integer = 3, fraction = 0, message = "Nominee ID cannot exceed 3 digits")
    private Integer nomineeId;
    @NotBlank(message = "Nominee name is required")
    private String nomineeName;
    @Pattern(regexp = "\\d{10}", message = "Nominee phone must be exactly 10 digits")

    private String nomineePhone;
    @NotBlank(message = "nominee relation must be required" )
    private String nomineeRelation;
    @Min(value = 1, message = "Nominee share must be at least 1%")
    @Max(value = 100, message = "Nominee share cannot exceed 100%")
    private Integer nomineeShare;

    @ManyToOne
    @JoinColumn(name = "userId")
    private User user;

}
