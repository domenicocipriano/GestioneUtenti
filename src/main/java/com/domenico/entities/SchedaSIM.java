package com.domenico.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "scheda_sim")
public class SchedaSIM {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	@Column(name = "numero_telefono", nullable = false, unique = true)
	String numeroTelefono;
	String operatore;
	
	@JsonBackReference // Prevents infinite recursion during serialization
	@ManyToOne
	@JoinColumn(name = "utente_id",nullable = true)
	private Utente utente; // Assuming you want to link this SIM card to a user
	
	public SchedaSIM() {
		// Default constructor
	}
	public SchedaSIM(String numeroTelefono, String operatore) {
		this.numeroTelefono = numeroTelefono;
		this.operatore = operatore;
	}
	public SchedaSIM(String numeroTelefono, String operatore, Utente utente) {
		this(numeroTelefono, operatore);
		this.utente = utente;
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
	public Utente getUtente() {
		return utente;
	}
	public void setUtente(Utente utente) {
		this.utente = utente;
	}
	@Override
	public String toString() {
		return "SchedaSIM [id=" + id + ", numeroTelefono=" + numeroTelefono + ", operatore=" + operatore + ", utente="
				+ utente + "]";
	}
	
	

}
