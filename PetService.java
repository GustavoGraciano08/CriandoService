package com.atividade2.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.atividade2.Entity.Pet;
import com.atividade2.Repository.PetRepository;

@Service
public class PetService {
	private final PetRepository petRepository;
	
	public PetService (PetRepository petRepository) {
		this.petRepository = petRepository;
	}
	public Pet savePet(Pet pet) {
		return petRepository.save(pet);
	}
	public Pet getPetById(Long id) {
		return petRepository.findById(id).orElse(null);
	}
	
	public List<Pet> getAllPet() {
		return petRepository.findAll();
	}
	
	public boolean alteraPet (Long id, Pet alteraPet) {
		Optional<Pet> existePet = petRepository.findById(id);
		if (existePet.isPresent()) {
			petRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}

}

