package com.domenico.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

//@Log //permette di usare log.info, log.warning, log.severe ecc senza dover creare un'istanza di Logger	
@Getter //genera i metodi get
@Setter //genera i metodi set

@ToString //genera il metodo toString
@AllArgsConstructor //genera il costruttore con tutti gli argomenti
//@NoArgsConstructor //genera il costruttore senza argomenti
//@Data //equivale a mettere tutti i precedenti
//@EqualsAndHashCode //genera i metodi equals e hashCode
//@RequiredArgsConstructor //genera il costruttore con gli argomenti non null
//@ToString(exclude = "id") //esclude il campo id dal metodo toString
@Entity
public class Test {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private String cognome;

}
