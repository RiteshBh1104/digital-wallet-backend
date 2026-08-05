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

	Page<User> findByEnabledTrue(Pageable pageable);

	Page<User> findByFirstName(String search, Pageable pageable);

	@Query("""
			SELECT u
			FROM User u
			WHERE u.enabled = true
			  AND (
			       LOWER(u.firstName) LIKE LOWER(CONCAT('%', :search, '%'))
			    OR LOWER(u.lastName)  LIKE LOWER(CONCAT('%', :search, '%'))
			    OR LOWER(u.email)     LIKE LOWER(CONCAT('%', :search, '%'))
			    OR LOWER(u.phone)     LIKE LOWER(CONCAT('%', :search, '%'))
			  )
			""")
	Page<User> searchUsers(
			@Param("search") String search,
			Pageable pageable
	);

}