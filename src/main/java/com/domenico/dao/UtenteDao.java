package com.domenico.dao;

import org.springframework.stereotype.Repository;

import com.domenico.entities.Utente;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class UtenteDao {
	
	@PersistenceContext
	private EntityManager em;
	
	public void save(Utente utente) {	//metodo per salvare un utente
		em.persist(utente); //persist per salvare l'oggetto nel database
	}
	public Utente getById(Long id) {
		return em.find(Utente.class, id); //find per cercare un oggetto nel database
	}
	

}
