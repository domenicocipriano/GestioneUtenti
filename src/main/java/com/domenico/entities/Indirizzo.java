package com.domenico.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Indirizzo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false)
	private String via;
	@Column(nullable = false)
	private String citta;
	@Column(nullable = false, length = 5)
	private String cap;
	@Column(nullable = false, length = 2)
	private String provincia;
	@OneToOne(mappedBy = "indirizzo") // Assuming you have a relationship with Utente
	private Utente utente; // Assuming you want to link this address to a user
	
	public Indirizzo() {
		// Default constructor
	}
	public Indirizzo(Long id, String via, String citta, String cap, String provincia) {
		this.id = id;
		this.via = via;
		this.citta = citta;
		this.cap = cap;
		this.provincia = provincia;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getVia() {
		return via;
	}
	public void setVia(String via) {
		this.via = via;
	}
	public String getCitta() {
		return citta;
	}
	public void setCitta(String citta) {
		this.citta = citta;
	}
	public String getCap() {
		return cap;
	}
	public void setCap(String cap) {
		this.cap = cap;
	}
	public String getProvincia() {
		return provincia;
	}
	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}
	public String toString() {
		return "Indirizzo [id=" + id + ", via=" + via + ", citta=" + citta + ", cap=" + cap + ", provincia=" + provincia + "]";
	}

}
