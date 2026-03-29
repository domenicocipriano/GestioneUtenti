package com.domenico.dto;

import java.util.List;

public class RuoloDTO {
	public Long id;
	public String nome;
	List<UtenteDTO> utenti;
	
	public RuoloDTO() {
	}
	public RuoloDTO(Long id, String nome, List<UtenteDTO> utenti) {
		this.id = id;
		this.nome = nome;
		this.utenti = utenti;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public List<UtenteDTO> getUtenti() {
		return utenti;
	}
	public void setUtenti(List<UtenteDTO> utenti) {
		this.utenti = utenti;
	}
	

}
