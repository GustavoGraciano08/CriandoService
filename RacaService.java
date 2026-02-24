package com.atividade2.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.atividade2.Entity.Raca;
import com.atividade2.Repository.RacaRepository;


@Service
public class RacaService {
private final RacaRepository racaRepository;
	
	public RacaService (RacaRepository racaRepository) {
		this.racaRepository = racaRepository;
	}
	public Raca saveRaca(Raca raca) {
		return racaRepository.save(raca);
	}
	public Raca getRacaById(Long id) {
		return racaRepository.findById(id).orElse(null);
	}
	
	public List<Raca> getAllRaca() {
		return racaRepository.findAll();
	}
	
	public boolean alteraRaca (Long id, Raca alteraRaca) {
		Optional<Raca> existeRaca = racaRepository.findById(id);
		if (existeRaca.isPresent()) {
			racaRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}

}
