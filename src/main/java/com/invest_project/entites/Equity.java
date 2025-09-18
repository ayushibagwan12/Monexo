package com.invest_project.entites;

import com.invest_project.enums.EquityType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Equity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String companyName;
    private BigDecimal currentPrice;
    @Enumerated(EnumType.STRING)
    private EquityType type;
    private String exchange;



}
