package com.domenico.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.domenico.dto.CredenzialeDTO;
import com.domenico.entities.Credenziale;
import com.domenico.models.CredenzialeMapper;
import com.domenico.reposotories.CredenzialeRepository;

@Service
public class CredenzialeService {
	
	private CredenzialeRepository credenzialeRepository;
	
	public CredenzialeService(CredenzialeRepository credenzialeRepository) {
		this.credenzialeRepository = credenzialeRepository;
	}
	public Credenziale saveCredenziale(Credenziale credenziale) {
		if (credenziale == null || credenziale.getUsername() == null || credenziale.getPassword() == null) {
			return null; // or throw an exception
		}
		return credenzialeRepository.save(credenziale);
	}
	public List<Credenziale> getAllCredenziali() {
		return credenzialeRepository.findAll();
	}
	public List<CredenzialeDTO> getAllCredenzialeDTO() {
		return credenzialeRepository.findAll().stream()
				.map(CredenzialeMapper::toCredenziale).collect(Collectors.toList());
	}
}
