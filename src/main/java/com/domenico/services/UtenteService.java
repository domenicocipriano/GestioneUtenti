package com.domenico.services;

import java.util.List;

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

}
