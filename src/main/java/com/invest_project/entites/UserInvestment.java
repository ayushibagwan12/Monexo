package com.invest_project.entites;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UserInvestment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int investmentId;
    private BigDecimal price;
    private Integer quantity;
    private LocalDate investmentDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "shareId")
    private ShareFunds shareFunds;


}
