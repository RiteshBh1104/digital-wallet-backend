package com.wallet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wallet.entity.Kyc;

public interface KycRepository extends JpaRepository<Kyc, Long> {

	boolean existsByAadhaarCard(String aadhaarNumber);

	boolean existsByPanCard(String panNumber);


}
