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

import com.domenico.dto.IndirizzoDTO;
import com.domenico.dto.SchedaSimDTO;
import com.domenico.entities.SchedaSIM;
import com.domenico.services.SchedaSIMService;

@RestController
public class SchedaSIMController {
	
	private SchedaSIMService schedaSIMService;
	
	Logger LOGGER = Logger.getLogger(SchedaSIMController.class.getName());
	
	public SchedaSIMController(SchedaSIMService schedaSIMService) {
		this.schedaSIMService = schedaSIMService;
	}
	
	@PostMapping("/api/schedaSIM")
	public ResponseEntity<String> createSchedaSIM(@RequestBody SchedaSIM schedaSIM) {
		System.out.println("Received SchedaSIM: " + schedaSIM);
		if (schedaSIM.getNumeroTelefono() == null || schedaSIM.getOperatore() == null) {
			LOGGER.warning("SchedaSIM cannot be null");
			return ResponseEntity.badRequest().body("SchedaSIM cannot be null");
		}
		
		SchedaSIM createdSchedaSIM = schedaSIMService.createSchedaSIM(schedaSIM);
		if (createdSchedaSIM == null) {
			LOGGER.severe("Failed to create SchedaSIM");
			return ResponseEntity.status(500).body("Failed to create SchedaSIM");
		}
		URI location = URI.create("/api/schedaSIM/" + schedaSIM.getId());
		return ResponseEntity.status(HttpStatus.CREATED).header("Location", location.toString())
				
				.body("SchedaSIM created successfully with ID: " + schedaSIM.getId());
		
		
	}
	@GetMapping("/api/schedaSIM")
	public ResponseEntity<List<SchedaSIM>> getAllSchedeSIM() {
		// TODO Auto-generated method stub
		return ResponseEntity.ok(schedaSIMService.getAllSchedeSIM());
	}
	@GetMapping("/api/schedaSimDTO")
	public ResponseEntity<List<SchedaSimDTO>>getAllSchedeSimDTO() {
		List<SchedaSimDTO> schedeSimDTO = schedaSIMService.getAllSchedeSimDTO();
		if (schedeSimDTO.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(schedeSimDTO);
	}
}
