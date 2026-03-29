package com.domenico.controllers;

import java.net.URI;
import java.util.List;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.domenico.entities.Utente;
import com.domenico.services.UtenteService;

@RestController
public class UtenteController {
	
	Logger LOGGER = Logger.getLogger(UtenteController.class.getName());
	
	private UtenteService utenteService;
	
	public UtenteController(UtenteService utenteService) {
		this.utenteService = utenteService;
	}
	@PostMapping("/api/utente")
	public ResponseEntity<String> createUtente(@RequestBody Utente utente) {
		if (utente.getNome() == null || utente.getCognome()== null) {
			LOGGER.warning("Utente cannot be null");
			return ResponseEntity.badRequest().body("Utente cannot be null");
		}
		Utente createdUtente = utenteService.saveUtente(utente);
		if (createdUtente == null) {
			LOGGER.severe("Failed to create Utente");
			return ResponseEntity.status(500).body("Failed to create Utente");
		}
		URI location = URI.create("/api/utente/" + utente.getId());
		System.out.println(utente);
		return ResponseEntity.status(HttpStatus.CREATED).header("Location", location.toString())
				
				.body("Utente created successfully with ID: " + utente.getId());
		
		
	}
	@GetMapping("/api/utente")
	public ResponseEntity<List<Utente>>getAllUtenti() {
		List<Utente> utenti = utenteService.getAllUtenti();
		if (utenti.isEmpty()) {
			LOGGER.info("No utenti found");
			return ResponseEntity.noContent().build();
		}
		LOGGER.info("Retrieved " + utenti.size() + " utenti");
		return ResponseEntity.ok(utenti);
		
	}
	@GetMapping("/api/utente/{id}")
	public ResponseEntity<String> getUtenteById(@PathVariable Long id) {
		if (id <= 0) {
			LOGGER.warning("Invalid ID provided: " + id);
			return ResponseEntity.badRequest().body("Invalid ID provided: " + id);
		}
		Utente utenteTrovato = utenteService.getUtenteById(id);
		if (utenteTrovato == null) {
			LOGGER.warning("Utente with ID " + id + " not found");
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body("Utente with ID " + id + " not found");
		}
		LOGGER.info("Utente with ID " + id + " found");
		return ResponseEntity.status(HttpStatus.OK)
				.body("Utente trovato: "+utenteTrovato);
	}
	@DeleteMapping("/api/utente/{id}")
	public ResponseEntity<String> deleteUtenteById(@PathVariable Long id) {
		if (id <= 0) {
			LOGGER.warning("Invalid ID provided: " + id);
			return ResponseEntity.badRequest().body("Invalid ID provided: " + id);
		}
		Utente utenteTrovato = utenteService.deleteUtenteById(id);
		if (utenteTrovato == null) {
			LOGGER.warning("Utente with ID " + id + " not found");
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body("Utente with ID " + id + " not found");
		}
		LOGGER.info("Utente with ID " + id + " deleted");
		return ResponseEntity.status(HttpStatus.OK)
				.body("Utente deleted: "+utenteTrovato);
	}
	@PutMapping("/api/utente/sospeso/{id}")
	public ResponseEntity<String> sospUtenteById(@PathVariable Long id) {
		if (id <= 0) {
			LOGGER.warning("Invalid ID provided: " + id);
			return ResponseEntity.badRequest().body("Invalid ID provided: " + id);
		}
		Utente utenteSospeso = utenteService.sospendiUtenteById(id);
		if (utenteSospeso == null) {
			LOGGER.warning("Utente with ID " + id + " not found");
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body("Utente with ID " + id + " not found");
		}
		return ResponseEntity.status(HttpStatus.OK)
				.body("Utente Sospeso: "+utenteSospeso);
	}

}
