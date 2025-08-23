package com.domenico.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.domenico.entities.Utente;
import com.domenico.reposotories.UtenteRepository;

@Service
public class UtenteService {
	
	private UtenteRepository utenteRepository;
	
	public UtenteService(UtenteRepository utenteRepository) {
		this.utenteRepository = utenteRepository;
	}
	public Utente saveUtente(Utente utente) {
		if (utente == null || utente.getNome() == null || utente.getCognome() == null) {
			return null; // or throw an exception
		}
		return utenteRepository.save(utente);
	}
	public List<Utente> getAllUtenti() {
		return utenteRepository.findAll();
	}
	public Utente getUtenteById(Long id) {
		Optional<Utente>utenteTrovatoOptional = utenteRepository.findById(id);
		if (utenteTrovatoOptional.isEmpty()) {
			return null; // or throw an exception
		}
		Utente utenteTrovato = utenteTrovatoOptional.get();
		
		return utenteTrovato;
	}
}
