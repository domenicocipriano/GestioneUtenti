package com.domenico.controllers;

import java.net.URI;
import java.util.List;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.domenico.dto.CredenzialeDTO;
import com.domenico.entities.Credenziale;
import com.domenico.services.CredenzialeService;

@RestController
public class CredenzialeController {
	
	private CredenzialeService credenzialeService;
	
	Logger LOGGER = Logger.getLogger(CredenzialeController.class.getName());
	
	public CredenzialeController(CredenzialeService credenzialeService) {
		this.credenzialeService = credenzialeService;
	}
	
	@PostMapping("/api/credenziale")
	public ResponseEntity<String> createCredenziale(@RequestBody Credenziale credenziale) {
		if (credenziale.getUsername() == null || credenziale.getPassword() == null ) {
			LOGGER.warning("Credenziale cannot be null");
			return ResponseEntity.badRequest().body("Credenziale cannot be null");
		}
		Credenziale createdCredenziale = credenzialeService.saveCredenziale(credenziale);
		if (createdCredenziale == null) {
			return ResponseEntity.status(500).body("Failed to create Credenziale");
		}
		URI location = URI.create("/api/credenziale/" + credenziale.getId());
		return ResponseEntity.status(HttpStatus.CREATED).header("Location", location.toString())
				.body("Credenziale created successfully with ID: " + credenziale.getId());
		
	}
	@GetMapping("/api/credenziale")
	public ResponseEntity <List<Credenziale>> getAllCredenziali() {
		List<Credenziale> credenziali = credenzialeService.getAllCredenziali();
		if (credenziali.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(credenziali);
	}
	@GetMapping("/api/credenzialeDTO")
	public ResponseEntity<List<CredenzialeDTO>> getAllCredenzialeDTO() {
		List<CredenzialeDTO> credenziali = credenzialeService.getAllCredenzialeDTO();
		if (credenziali.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(credenziali);
	}
}
