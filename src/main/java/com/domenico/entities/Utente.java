package com.domenico.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Utente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false)
	private String nome;
	@Column(nullable = false)
	private String cognome;
	
	@JsonManagedReference
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "credenziale_id", referencedColumnName = "id")
	private Credenziale credenziale;
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "indirizzo_id", referencedColumnName = "id")
	private Indirizzo indirizzo; // Assuming you want to add an address field later
	
	public Utente() {
	}
	
	public Utente(String nome, String cognome) {
		this.nome = nome;
		this.cognome = cognome;
	}
	public Utente(String nome, String cognome, Credenziale credenziale) {
		this(nome, cognome);
		this.credenziale = credenziale;
	}
	public Utente(String nome, String cognome, Credenziale credenziale,Indirizzo indirizzo) {
		this(nome, cognome, credenziale);
		this.indirizzo = indirizzo;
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
	public String getCognome() {
		return cognome;
	}
	public void setCognome(String cognome) {
		this.cognome = cognome;
	}
	public Credenziale getCredenziale() {
		return credenziale;
	}
	public void setCredenziale(Credenziale credenziale) {
		this.credenziale = credenziale;
	}
	@Override
	public String toString() {
		return "Utente [id=" + id + ", nome=" + nome + ", cognome=" + cognome + ", credenziale=" + credenziale + ", indirizzo=" + indirizzo + "]";
	}
	

}
