package com.domenico.dto;

public class CredenzialeDTO {
	
	private Long id;
	private String username;
	private String password;
	private UtenteDTO utenteDTO;
	
	public CredenzialeDTO() {
		// Default constructor
	}
	public CredenzialeDTO(Long id, String username, String password, UtenteDTO utenteDTO) {
		this.id = id;
		this.username = username;
		this.password = password;
		this.utenteDTO = utenteDTO;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public UtenteDTO getUtenteDTO() {
		return utenteDTO;
	}
	public void setUtenteDTO(UtenteDTO utenteDTO) {
		this.utenteDTO = utenteDTO;
	}
	

}
