package com.domenico.controllers;



import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.domenico.services.EnrollmentService;

@RestController
public class EnrollmentController {
	
	
	private final EnrollmentService enrollmentService;
	
	public EnrollmentController(EnrollmentService enrollmentService) {
		this.enrollmentService = enrollmentService;
	}
	@PostMapping("/api/enroll/{idUtente}/{idRuolo}")
	public String enrollRuoloInUtente(@PathVariable Long idUtente,@PathVariable Long idRuolo) {
		enrollmentService.enrollmentRuoloInUtente(idUtente, idRuolo);
		return "Ruolo assegnato con successo";
	}

}
