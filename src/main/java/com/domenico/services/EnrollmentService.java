package com.domenico.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.domenico.entities.Ruolo;
import com.domenico.entities.Utente;
import com.domenico.reposotories.RuoloRepository;
import com.domenico.reposotories.UtenteRepository;

@Service
public class EnrollmentService {
	
	private final UtenteRepository utenteRepository; //per recuperare l'utente
	private final RuoloRepository ruoloRepository; //per recuperare il ruolo
	
	
	public EnrollmentService(UtenteRepository utenteRepository, RuoloRepository ruoloRepository) {
		this.utenteRepository = utenteRepository;
		this.ruoloRepository = ruoloRepository;
	}
	
	public void enrollmentRuoloInUtente(Long idUtente, Long idRuolo) {
		Optional<Utente>utenteOpt = utenteRepository.findById(idUtente); //recupero utente
		Optional<Ruolo>ruoloOpt = ruoloRepository.findById(idRuolo); //recupero ruolo
		if(utenteOpt.isPresent() && ruoloOpt.isPresent()) { //se entrambi sono presenti
			Utente utente = utenteOpt.get();
			Ruolo ruolo = ruoloOpt.get();
			utente.aggiungiRuolo(ruolo);
			utenteRepository.save(utente);
		}
	}

}
