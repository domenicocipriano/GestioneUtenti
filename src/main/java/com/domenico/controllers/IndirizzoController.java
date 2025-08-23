package com.domenico.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.domenico.dto.IndirizzoDTO;
import com.domenico.entities.Indirizzo;
import com.domenico.services.IndirizzoService;

@RestController
public class IndirizzoController {
	
	private IndirizzoService indirizzoService;
	
	public IndirizzoController(IndirizzoService indirizzoService) {
		this.indirizzoService = indirizzoService;
	}
	@PostMapping("/api/indirizzo")
	public ResponseEntity<Indirizzo> createIndirizzo(@RequestBody Indirizzo indirizzo) {
		if(indirizzo.getProvincia().length() != 2) {
			return ResponseEntity.badRequest().body(null);
		}
		Indirizzo createdIndirizzo = indirizzoService.createIndirizzo(indirizzo);
		if (createdIndirizzo == null) {
			return ResponseEntity.badRequest().build();
		}
		URI location = URI.create("/indirizzo/" + createdIndirizzo.getId());
		
		return ResponseEntity.status(HttpStatus.CREATED).header("location", location.toString())
				.body(createdIndirizzo);
				
	}
	@GetMapping("/api/indirizzo")
	public ResponseEntity<List<Indirizzo>> getAllIndirizzi() {
		List<Indirizzo> indirizzi = indirizzoService.getAllIndirizzi();
		if (indirizzi.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(indirizzi);
	}
	@GetMapping("/api/indirizzoDTO")
	public ResponseEntity<List<IndirizzoDTO>>getAllIndirizziDTO() {
		List<IndirizzoDTO> indirizziDTO = indirizzoService.getAllIndirizziDTO();
		if (indirizziDTO.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(indirizziDTO);
	}

}
