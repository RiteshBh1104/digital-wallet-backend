package com.wallet.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.wallet.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	
	boolean existsByEmailAndEnabledTrue(String email);
	
	boolean existsByPhoneAndEnabledTrue(String phone);

	Optional<User> findByEmailAndEnabledTrue(String email);

	Optional<User> findByPhoneAndEnabledTrue(String phone);

	Page<User> findByFirstName(String search, Pageable pageable);

	Optional<User> findByIdAndEnabledTrue(String receiverId);


}