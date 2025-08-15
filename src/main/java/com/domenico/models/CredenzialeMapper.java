package com.domenico.models;

import com.domenico.dto.CredenzialeDTO;
import com.domenico.dto.UtenteDTO;
import com.domenico.entities.Credenziale;
import com.domenico.entities.Utente;

public class CredenzialeMapper {
	
	public static CredenzialeDTO toCredenziale(Credenziale credenziale) {
		Utente utente = credenziale.getUtente(); // Assuming Credenziale has a method getUtente() that returns an Utente object
		UtenteDTO utenteDTO = null;
		if (utente != null) {
			utenteDTO = new UtenteDTO(utente.getId(), utente.getNome(), utente.getCognome());
		}
		return new CredenzialeDTO(credenziale.getId(), credenziale.getUsername(), credenziale.getPassword(), utenteDTO);
	}
		

}
