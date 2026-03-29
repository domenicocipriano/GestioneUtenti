package com.domenico.models;

import java.util.List;
import java.util.stream.Collectors;

import com.domenico.dto.RuoloDTO;
import com.domenico.dto.UtenteDTO;
import com.domenico.entities.Ruolo;

public class RuoloMapper {
	
//	public static IndirizzoDTO toIndirizzo(Indirizzo indirizzo) {
//		Utente utente = indirizzo.getUtente(); // Assuming Credenziale has a method getUtente() that returns an Utente object
//		UtenteDTO utenteDTO = null;
//		if (utente != null) {
//			utenteDTO = new UtenteDTO(utente.getId(), utente.getNome(), utente.getCognome());
//		}
//		return new IndirizzoDTO(indirizzo.getId(), indirizzo.getVia(),indirizzo.getCap(),indirizzo.getCitta(),indirizzo.getProvincia(), utenteDTO);
//	}
	public static RuoloDTO toRuolo(Ruolo ruolo) {
		List<UtenteDTO> utentiDTO = ruolo.getUtenti().stream()
				.map(utente -> new UtenteDTO(utente.getId(), utente.getNome(), utente.getCognome()))
				.collect(Collectors.toList());
		return new RuoloDTO(ruolo.getId(), ruolo.getNome(), utentiDTO);
	}
		

}
