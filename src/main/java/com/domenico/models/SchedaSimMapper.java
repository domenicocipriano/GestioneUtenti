package com.domenico.models;

import com.domenico.dto.SchedaSimDTO;
import com.domenico.dto.UtenteDTO;
import com.domenico.entities.SchedaSIM;
import com.domenico.entities.Utente;

public class SchedaSimMapper {
	
	public static SchedaSimDTO toSchedaSim(SchedaSIM schedaSim) {
		Utente utente = schedaSim.getUtente(); // Assuming Credenziale has a method getUtente() that returns an Utente object
		UtenteDTO utenteDTO = null;
		if (utente != null) {
			utenteDTO = new UtenteDTO(utente.getId(), utente.getNome(), utente.getCognome());
		}
		return new SchedaSimDTO(schedaSim.getId(), schedaSim.getNumeroTelefono(),schedaSim.getOperatore(), utenteDTO);
	}
		

}
