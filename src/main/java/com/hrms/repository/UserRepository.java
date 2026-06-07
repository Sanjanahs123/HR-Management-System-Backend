package com.hrms.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hrms.entity.Role;
import com.hrms.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByEmail(String email);
	Optional<User> findByRole(Role role);
	
	boolean existsByRole(Role role);
	
	long countByRole(Role role);
}
