package com.atividade2.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.atividade2.Entity.Vacinacao;
import com.atividade2.Repository.VacinacaoRepository;

@Service
public class VacinacaoService {
private final VacinacaoRepository vacinacaoRepository;
	
	public VacinacaoService (VacinacaoRepository vacinacaoRepository) {
		this.vacinacaoRepository = vacinacaoRepository;
	}
	public Vacinacao saveVacinacao(Vacinacao vacinacao) {
		return vacinacaoRepository.save(vacinacao);
	}
	public Vacinacao getVacinacaoById(Long id) {
		return vacinacaoRepository.findById(id).orElse(null);
	}
	
	public List<Vacinacao> getAllVacinacao() {
		return vacinacaoRepository.findAll();
	}
	
	public boolean alteraVacinacao (Long id, Vacinacao alteraVacinacao) {
		Optional<Vacinacao> existeVacinacao = vacinacaoRepository.findById(id);
		if (existeVacinacao.isPresent()) {
			vacinacaoRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}

}
