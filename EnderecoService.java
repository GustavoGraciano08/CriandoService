package com.atividade2.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.atividade2.Entity.Endereco;
import com.atividade2.Repository.EnderecoRepository;

@Service
public class EnderecoService {
private final EnderecoRepository enderecoRepository;
	
	public EnderecoService (EnderecoRepository enderecoRepository) {
		this.enderecoRepository = enderecoRepository;
	}
	public Endereco saveEndereco(Endereco endereco) {
		return enderecoRepository.save(endereco);
	}
	public Endereco getEnderecoById(Long id) {
		return enderecoRepository.findById(id).orElse(null);
	}
	
	public List<Endereco> getAllEndereco() {
		return enderecoRepository.findAll();
	}
	
	public boolean alteraEndereco (Long id, Endereco alteraEndereco) {
		Optional<Endereco> existeEndereco = enderecoRepository.findById(id);
		if (existeEndereco.isPresent()) {
			enderecoRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}

}
