package com.domenico.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.domenico.dto.RuoloDTO;
import com.domenico.entities.Ruolo;
import com.domenico.models.RuoloMapper;
import com.domenico.reposotories.RuoloRepository;

@Service
public class RuoloService {
	
	private RuoloRepository ruoloRepository;
	
	public RuoloService(RuoloRepository ruoloRepository) {
		this.ruoloRepository = ruoloRepository;
	}
	
	public Ruolo saveRuolo(Ruolo ruolo) {
		if (ruolo == null || ruolo.getNome() == null) {
			return null; // or throw an exception
		}
		return ruoloRepository.save(ruolo);
	}
	
//	public List<IndirizzoDTO>getAllIndirizziDTO() {
//		return indirizzoRepository.findAll().stream()
//				.map(IndirizzoMapper::toIndirizzo).collect(Collectors.toList());
//	}
	
	public List<RuoloDTO> getAllRuoliDTO() {
		return ruoloRepository.findAll().stream()
				.map(RuoloMapper::toRuolo).collect(Collectors.toList());
	}

}
