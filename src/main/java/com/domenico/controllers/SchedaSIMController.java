package com.domenico.controllers;

import java.net.URI;
import java.util.List;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.domenico.dto.SchedaSimDTO;
import com.domenico.entities.SchedaSIM;
import com.domenico.entities.Utente;
import com.domenico.services.SchedaSIMService;
import com.domenico.services.UtenteService;

@RestController
public class SchedaSIMController {
	
	private SchedaSIMService schedaSIMService;
	private UtenteService utenteService;
	
	Logger LOGGER = Logger.getLogger(SchedaSIMController.class.getName());
	
	public SchedaSIMController(SchedaSIMService schedaSIMService,UtenteService utenteService) {
		this.utenteService = utenteService;
		this.schedaSIMService = schedaSIMService;
	}
	
	@PostMapping("/api/schedaSIM")
	public ResponseEntity<String> createSchedaSIM(@RequestBody SchedaSIM schedaSIM) {
		Utente u = utenteService.getUtenteById(schedaSIM.getUtente().getId());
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
				
				.body("SchedaSIM created successfully with ID: " + schedaSIM.getId()+ " for Utente: "+u.getNome()+" "+u.getCognome());
			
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
//	@GetMapping("/api/schedaSIM/utente/{utenteId}")
//	public ResponseEntity<List<SchedaSIM>> getSchedeSIMByUtenteId(Long utenteId) {
//		return schedaSIMService.getSchedeSIMByUtenteId(utenteId) == null ?
//				ResponseEntity.noContent().build() :
//					ResponseEntity.ok(schedaSIMService.getSchedeSIMByUtenteId(utenteId));
//		
//	}
//	@GetMapping("/api/schedaSIM/utente/{utenteId}")
//	public List<SchedaSIM>getSchedeSIMByUtenteId(@PathVariable Long utenteId){
//		return schedaSIMService.getSchedeSIMByUtenteId(utenteId);
//	}
	@GetMapping("/api/schedaSIM/utente/{utenteId}")
	public ResponseEntity<List<SchedaSIM>>getSchedeSIMByUtenteIdNew(@PathVariable Long utenteId){
		List<SchedaSIM> schedeSim = schedaSIMService.getSchedeSIMByUtenteId(utenteId);
		if (schedeSim == null || schedeSim.isEmpty()) {
			LOGGER.info("No SchedaSIM found for Utente ID: " + utenteId);
			return ResponseEntity.noContent().build(); // Return an empty list if no SIM cards are found
		}
		return ResponseEntity.ok(schedeSim);
	}
}
