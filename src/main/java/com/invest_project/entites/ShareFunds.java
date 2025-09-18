package com.invest_project.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;




@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ShareFunds {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ShareId;
    private String fundName;
    private BigDecimal fundAmount;
    @ManyToOne
    @JoinColumn(name = "categoryId")
    private Category category;

}

