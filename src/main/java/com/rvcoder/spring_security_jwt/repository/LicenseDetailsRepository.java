package com.rvcoder.spring_security_jwt.repository;

import com.rvcoder.spring_security_jwt.entity.LicenseDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LicenseDetailsRepository extends JpaRepository<LicenseDetails,Integer> {
}
