package com.symplifica.employee_api.repository;

import com.symplifica.employee_api.model.Benefit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BenefitRepository extends JpaRepository<Benefit, Long> {
}
