package com.domenico.reposotories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.domenico.entities.Utente;

public interface UtenteRepository extends JpaRepository<Utente, Long> {
	public Utente findByNomeAndCognome(String nome, String cognome);
	public Utente findByNome(String nome);
	public Utente findByCognome(String cognome);

	// Custom query methods can be defined here if needed
	// For example, to find users by their name or other attributes
	// List<Utente> findByNome(String nome);

}
