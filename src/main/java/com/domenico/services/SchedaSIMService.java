package com.domenico.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.domenico.dto.SchedaSimDTO;
import com.domenico.entities.SchedaSIM;
import com.domenico.models.SchedaSimMapper;
import com.domenico.reposotories.SchedaSIMRepository;

@Service
public class SchedaSIMService {
	
	private SchedaSIMRepository schedaSIMRepository;
	
	public SchedaSIMService(SchedaSIMRepository schedaSIMRepository) {
		this.schedaSIMRepository = schedaSIMRepository;
	}
	
	public SchedaSIM createSchedaSIM(SchedaSIM schedaSIM) {
		return schedaSIMRepository.save(schedaSIM);
	}
	public List<SchedaSIM> getAllSchedeSIM() {
		return schedaSIMRepository.findAll();
	}
	public List<SchedaSimDTO> getAllSchedeSimDTO() {
		return schedaSIMRepository.findAll().stream()
				.map(SchedaSimMapper::toSchedaSim)
				.collect(Collectors.toList());
	}

}
