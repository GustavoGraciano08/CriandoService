package com.atividade2.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.atividade2.Entity.Tipo;
import com.atividade2.Repository.TipoRepository;

@Service
public class TipoService {
private final TipoRepository tipoRepository;
	
	public TipoService (TipoRepository tipoRepository) {
		this.tipoRepository = tipoRepository;
	}
	public Tipo saveTipo(Tipo tipo) {
		return tipoRepository.save(tipo);
	}
	public Tipo getTipoById(Long id) {
		return tipoRepository.findById(id).orElse(null);
	}
	
	public List<Tipo> getAllTipo() {
		return tipoRepository.findAll();
	}
	
	public boolean alteraTipo (Long id, Tipo alteraTipo) {
		Optional<Tipo> existeTipo = tipoRepository.findById(id);
		if (existeTipo.isPresent()) {
			tipoRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}

}
