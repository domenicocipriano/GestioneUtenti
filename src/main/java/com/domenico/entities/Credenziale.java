package com.domenico.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Table(name = "credenziale",
		uniqueConstraints = @UniqueConstraint(columnNames = "username"))
@Entity
public class Credenziale {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false)
	//@Column(nullable = false, unique = true)
	private String username;
	@Column(nullable = false)
	private String password;
	
	@JsonBackReference
	@OneToOne(mappedBy = "credenziale")
	private Utente utente;
	
	public Credenziale() {
	}
	public Credenziale(String username, String password) {
		this.username = username;
		this.password = password;
	}
	public Credenziale(String username, String password, Utente utente) {
		this.username = username;
		this.password = password;
		this.utente = utente;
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
		if (username == null || username.isEmpty()) {
			throw new IllegalArgumentException("Username cannot be null or empty");
		}
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Utente getUtente() {
		return utente;
	}
	public void setUtente(Utente utente) {
		this.utente = utente;
	}
	@Override
	public String toString() {
		return "Credenziale [id=" + id + ", username=" + username + ", password=" + password + "]";
	}

	
	
}
