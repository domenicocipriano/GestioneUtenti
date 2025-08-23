package com.domenico.models;

import com.domenico.dto.IndirizzoDTO;
import com.domenico.dto.UtenteDTO;
import com.domenico.entities.Indirizzo;
import com.domenico.entities.Utente;

public class IndirizzoMapper {
	
	public static IndirizzoDTO toIndirizzo(Indirizzo indirizzo) {
		Utente utente = indirizzo.getUtente(); // Assuming Credenziale has a method getUtente() that returns an Utente object
		UtenteDTO utenteDTO = null;
		if (utente != null) {
			utenteDTO = new UtenteDTO(utente.getId(), utente.getNome(), utente.getCognome());
		}
		return new IndirizzoDTO(indirizzo.getId(), indirizzo.getVia(),indirizzo.getCap(),indirizzo.getCitta(),indirizzo.getProvincia(), utenteDTO);
	}
		

}
