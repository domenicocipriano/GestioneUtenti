package com.domenico.entities;

import java.time.LocalDateTime;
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
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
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
	@OneToMany(mappedBy = "utente", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<SchedaSIM> schedeSim; // Assuming you want to add SIM cards later
	
	@Column(name="data_creazione",updatable = false, nullable = false, columnDefinition = "TIMESTAMP")
	private LocalDateTime dataCreazione = LocalDateTime.now();
	
	@JsonManagedReference
	@ManyToMany(cascade = CascadeType.ALL)
	//@ManyToMany(cascade = CascadeType.PERSIST) 
	//@ManyToMany(cascade = CascadeType.MERGE) 
	//@ManyToMany(cascade = CascadeType.REMOVE)
	//@ManyToMany(cascade = CascadeType.REFRESH)
	//@ManyToMany(cascade = CascadeType.PERSIST,fetch = FetchType.LAZY) //per evitare il caricamento eccessivo
	//@ManyToMany(cascade = CascadeType.PERSIST,fetch = FetchType.EAGER) //caricameto eccessivo
	@JoinTable(
	    name = "utente_ruolo", //tabella di giunzione
	    joinColumns = @JoinColumn(name = "utente_id"), //colonna che fa riferimento a questa entità
	    inverseJoinColumns = @JoinColumn(name = "ruolo_id") //colonna che fa riferimento all'altra entità
	)
	private List<Ruolo> ruoli; // Assuming you want to add roles later
	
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
	public Utente(String nome, String cognome, Credenziale credenziale, List<SchedaSIM> schedeSim,
			Indirizzo indirizzo, UtenteStatus status, LocalDateTime dataCreazione) {
		this(nome, cognome, credenziale, schedeSim, indirizzo, status);
		this.dataCreazione = dataCreazione;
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
	public LocalDateTime getDataCreazionet() {
		return dataCreazione;
	}
	public void setDataCreazionet(LocalDateTime dataCreazione) {
		this.dataCreazione = dataCreazione;
	}
	public List<Ruolo> getRuoli() {
		return ruoli;
	}
	
	public void setRuoli(List<Ruolo> ruoli) {
		this.ruoli = ruoli;
	}
	public void aggiungiRuolo(Ruolo ruolo) {
		ruoli.add(ruolo);
		ruolo.getUtenti().add(this);
	}

	@Override
	public String toString() {
		return "Utente [id=" + id + ", nome=" + nome + ", cognome=" + cognome + ", credenziale=" + credenziale
				+ ", dataCreazione=" + dataCreazione + ", ruoli=" + ruoli + ", indirizzo=" + indirizzo + ", status="
				+ status + "]";
	}

	
	

	

	


	
	
	

}
