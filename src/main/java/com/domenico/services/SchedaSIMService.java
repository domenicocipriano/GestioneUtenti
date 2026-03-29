package com.domenico.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.domenico.dto.SchedaSimDTO;
import com.domenico.entities.SchedaSIM;
import com.domenico.entities.Utente;
import com.domenico.models.SchedaSimMapper;
import com.domenico.reposotories.SchedaSIMRepository;
import com.domenico.reposotories.UtenteRepository;

@Service
public class SchedaSIMService {
	
	private SchedaSIMRepository schedaSIMRepository;
	private UtenteRepository utenteRepository;
	
	public SchedaSIMService(SchedaSIMRepository schedaSIMRepository, UtenteRepository utenteRepository) {
		this.schedaSIMRepository = schedaSIMRepository;
		this.utenteRepository = utenteRepository;
		
	}
	
	public SchedaSIM createSchedaSIM(SchedaSIM schedaSIM) {
		return schedaSIMRepository.save(schedaSIM);
	}
	public List<SchedaSIM> getAllSchedeSIM() {
		return schedaSIMRepository.findAll();
	}
	public List<SchedaSimDTO> getAllSchedeSimDTO() {
		return schedaSIMRepository.findAll().stream()
				.map(SchedaSimMapper::toSchedaSim)
				.collect(Collectors.toList());
	}
	public List<SchedaSIM> getSchedeSIMByUtenteId(Long utenteId) {
//		return utenteRepository.findById(utenteId)
//				.map(Utente::getSchedeSim)
//				.orElseThrow(() -> new RuntimeException("Utente not found with id: " + utenteId));
		Optional<Utente>utenteTrovato = utenteRepository.findById(utenteId);
		if (utenteTrovato.isEmpty()) {
			return null;
		}
		Utente utente = utenteTrovato.get();
		return utente.getSchedeSim();
	}
	

}
