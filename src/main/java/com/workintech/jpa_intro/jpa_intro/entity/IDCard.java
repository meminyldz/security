package com.workintech.jpa_intro.jpa_intro.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "idcard", schema ="fsweb")
public class IDCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    private String cardNumber;

    @OneToOne(mappedBy = "idCard")
    private Employee employee;
}
