package com.symplifica.employee_api.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name="benefit")
public class Benefit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    @Column(name="benefit_name", nullable = false)
    private String benefitName;

    @Column(name="amount", nullable = false)
    private BigDecimal amount;

    @CreationTimestamp
    @Column(name="creation_date")
    private LocalDateTime creationDate;
}
