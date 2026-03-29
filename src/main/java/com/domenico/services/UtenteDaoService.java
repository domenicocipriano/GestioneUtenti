package com.domenico.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.domenico.dao.UtenteDao;
import com.domenico.entities.Utente;

import jakarta.transaction.Transactional;

@Service
public class UtenteDaoService {
	
	@Autowired
	private UtenteDao utenteDao;
	
	public UtenteDaoService() {
		
	}
	
	
	@Transactional
	public void createUtente(Utente utente) {
		utenteDao.save(utente);
	}
	
	
	
	
	public static void main(String[] args) {
		
		
	}

}
