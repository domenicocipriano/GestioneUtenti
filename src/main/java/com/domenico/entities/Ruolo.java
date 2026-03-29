package com.domenico.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Ruolo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	@JsonBackReference
	@ManyToMany(mappedBy = "ruoli")
	private List<Utente> utenti;
	
//	@Enumerated(EnumType.STRING)
//	public RuoloEnum ruoloEnum;
//	
	public Ruolo() {
	}
//	public Ruolo(String nome, RuoloEnum ruoloEnum) {
//		this.nome = nome;
//		this.ruoloEnum = ruoloEnum;
//	}
	public Ruolo(String nome) {
		this.nome = nome;
	}
	public Ruolo(String nome, List<Utente> utenti) {
		this(nome);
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
	public List<Utente> getUtenti() {
		return utenti;
	}
	public void setUtenti(List<Utente> utenti) {
		this.utenti = utenti;
	}
//	public RuoloEnum getRuoloEnum() {
//		return ruoloEnum;
//	}
//	public void setRuoloEnum(RuoloEnum ruoloEnum) {
//		this.ruoloEnum = ruoloEnum;
//	}
//	public String toString() {
//		return "Ruolo [id=" + id + ", nome=" + nome + ", ruoloEnum=" + ruoloEnum + "]";
//	}
	public String toString() {
		return "Ruolo [id=" + id + ", nome=" + nome + "]";
	}
	

}
