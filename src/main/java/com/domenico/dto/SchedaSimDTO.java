package com.domenico.dto;

public class SchedaSimDTO {
	
	private Long id;
	private String numeroTelefono;
	private String operatore;
	private UtenteDTO utenteDTO;
	
	public SchedaSimDTO() {
		// Default constructor
	}
	public SchedaSimDTO(Long id, String numeroTelefono, String operatore, UtenteDTO utenteDTO) {
		this.id = id;
		this.numeroTelefono = numeroTelefono;
		this.operatore = operatore;
		this.utenteDTO = utenteDTO;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNumeroTelefono() {
		return numeroTelefono;
	}
	public void setNumeroTelefono(String numeroTelefono) {
		this.numeroTelefono = numeroTelefono;
	}
	public String getOperatore() {
		return operatore;
	}
	public void setOperatore(String operatore) {
		this.operatore = operatore;
	}
	public UtenteDTO getUtenteDTO() {
		return utenteDTO;
	}
	public void setUtenteDTO(UtenteDTO utenteDTO) {
		this.utenteDTO = utenteDTO;
	}
	

}
