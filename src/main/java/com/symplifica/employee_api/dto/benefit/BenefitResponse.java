package com.symplifica.employee_api.dto.benefit;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class BenefitResponse {
    private String name;
    private BigDecimal total;
    private LocalDateTime creationDate;
}