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

import com.domenico.dto.RuoloDTO;
import com.domenico.entities.Ruolo;
import com.domenico.services.RuoloService;

@RestController
public class RuoloController {
	
	private RuoloService ruoloService;
	
	Logger LOGGER = Logger.getLogger(RuoloController.class.getName());
	
	public RuoloController(RuoloService ruoloService) {
		this.ruoloService = ruoloService;
	}
	
	@PostMapping("/api/ruolo")
	public ResponseEntity<String> createRuolo(@RequestBody Ruolo ruolo) {
		if (ruolo.getNome() == null || ruolo.getNome().isEmpty()) {
			return ResponseEntity.badRequest().body("Ruolo name cannot be null or empty");
		}
		Ruolo savedRuolo = ruoloService.saveRuolo(ruolo);
		LOGGER.info("Created Ruolo with ID: " + (savedRuolo != null ? savedRuolo.getId() : "null"));
		if (savedRuolo == null) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Failed to create Ruolo");
		}
		URI location = URI.create("/api/ruolo/" + savedRuolo.getId());
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.header("Location", location.toString()).body("Ruolo created with ID: " + savedRuolo.getId());
	}
	@GetMapping("/api/ruoloDTO")
	public ResponseEntity<List<RuoloDTO>>getAllRuoliiDTO() {
		List<RuoloDTO>ruoliDTO = ruoloService.getAllRuoliDTO();
		if (ruoliDTO.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(ruoliDTO);
	}

}
