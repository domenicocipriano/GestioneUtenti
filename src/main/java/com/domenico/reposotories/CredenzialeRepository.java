package com.domenico.reposotories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.domenico.entities.Credenziale;

public interface CredenzialeRepository extends JpaRepository<Credenziale, Long> {
	
	// Custom query methods can be defined here if needed
	// For example, to find a Credenziale by username:
	// Optional<Credenziale> findByUsername(String username);

}
