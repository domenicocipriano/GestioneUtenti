package com.domenico.reposotories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.domenico.entities.Indirizzo;

public interface IndirizzoRepository extends JpaRepository<Indirizzo, Long> {
	// This interface will automatically inherit methods for CRUD operations
	// from JpaRepository, such as save, findById, findAll, deleteById, etc.

}
