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
public interface AdminRepository extends JpaRepository<User, Long> {
	
	Optional<User> findByIdAndEnabledTrue(Long id);
	
	Optional<User> findById(Long id);	
	
	@Query("""
		    SELECT DISTINCT u
		    FROM User u
		    LEFT JOIN u.addresses a
		    WHERE u.enabled = true
		      AND (
		           LOWER(u.firstName) LIKE LOWER(CONCAT('%', :search, '%'))
		        OR LOWER(u.lastName)  LIKE LOWER(CONCAT('%', :search, '%'))
		        OR LOWER(u.email)     LIKE LOWER(CONCAT('%', :search, '%'))
		        OR LOWER(u.phone)     LIKE LOWER(CONCAT('%', :search, '%'))
		        OR LOWER(a.city)      LIKE LOWER(CONCAT('%', :search, '%'))
		        OR LOWER(a.state)     LIKE LOWER(CONCAT('%', :search, '%'))
		        OR LOWER(a.country)   LIKE LOWER(CONCAT('%', :search, '%'))
		        OR LOWER(a.pincode)   LIKE LOWER(CONCAT('%', :search, '%'))
		      )
		""")
	Page<User> searchUsers(
			@Param("search") String search,
			Pageable pageable
	);
	
	Page<User> findByEnabledTrue(Pageable pageable);

}
