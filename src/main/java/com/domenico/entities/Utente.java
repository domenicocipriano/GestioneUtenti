package com.domenico.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Utente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false,length = 50)
	private String nome;
	@Column(nullable = false, length = 50)
	private String cognome;
	
	@JsonManagedReference
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "credenziale_id", referencedColumnName = "id")
	private Credenziale credenziale;
	@JsonManagedReference
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "utente")
	private List<SchedaSIM> schedeSim; // Assuming you want to add SIM cards later
	
	
	@JsonManagedReference
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "indirizzo_id", referencedColumnName = "id")
	private Indirizzo indirizzo; // Assuming you want to add an address field later
	
	@Enumerated(EnumType.STRING)
	private UtenteStatus status = UtenteStatus.ACTIVE; // Default status
	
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
	public Utente(String nome, String cognome, Credenziale credenziale, Indirizzo indirizzo,
			UtenteStatus status) {
		this(nome, cognome, credenziale, indirizzo);
		this.status = status;
	}
	public Utente(String nome, String cognome, Credenziale credenziale, List<SchedaSIM> schedeSim,
			Indirizzo indirizzo, UtenteStatus status) {
		this(nome, cognome, credenziale, indirizzo, status);
		this.schedeSim = schedeSim;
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
	public Indirizzo getIndirizzo() {
		return indirizzo;
	}	
	public void setIndirizzo(Indirizzo indirizzo) {
		this.indirizzo = indirizzo;
	}
	public UtenteStatus getStatus() {
		return status;
	}
	public void setStatus(UtenteStatus status) {
		this.status = status;
	}
	public List<SchedaSIM> getSchedeSim() {
		return schedeSim;
	}
	public void setSchedeSim(List<SchedaSIM> schedeSim) {
		this.schedeSim = schedeSim;
	}

	@Override
	public String toString() {
		return "Utente [id=" + id + ", nome=" + nome + ", cognome=" + cognome + ", credenziale=" + credenziale
				+ ", schedeSim=" + schedeSim + ", indirizzo=" + indirizzo + ", status=" + status + "]";
	}
	

	


	
	
	

}
