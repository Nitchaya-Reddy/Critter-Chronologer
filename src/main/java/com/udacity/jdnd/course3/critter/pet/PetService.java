package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class PetService {
    private final PetRepository petRepository;

    private final CustomerRepository customerRepository;

    public PetService(PetRepository petRepository, CustomerRepository customerRepository) {
        this.petRepository = petRepository;
        this.customerRepository = customerRepository;
    }

    private PetDTO toDTO(Pet pet){
        PetDTO petDTO = new PetDTO();
        petDTO.setType(pet.getType());
        petDTO.setName(pet.getName());
        petDTO.setOwnerId(pet.getCustomer().getId());
        petDTO.setBirthDate(pet.getBirthDate());
        petDTO.setNotes(pet.getNotes());
        petDTO.setId(pet.getId());
        return petDTO;

    }

    public PetDTO storePet(PetDTO petDTO){
        Long ownerId= petDTO.getOwnerId();
        Customer customer= customerRepository.findById(ownerId).orElse(null);

        if(customer==null){
            throw new IllegalArgumentException("Customer wit ID"+ ownerId+ " not found");
        }

        Pet pet = new Pet();
        pet.setType(petDTO.getType());
        pet.setBirthDate(petDTO.getBirthDate());
        pet.setName(petDTO.getName());
        pet.setNotes(petDTO.getNotes());
        pet.setCustomer(customer);

        Pet savedPet =petRepository.save(pet);

        customer.insertPet(savedPet);
        customerRepository.save(customer);
        return toDTO(savedPet);

    }


    public PetDTO getPetById(Long petId){
        Pet pet= petRepository.findById(petId).orElse(null);

        if(pet==null){
            throw  new IllegalArgumentException("Pet with ID"+ petId+ "not found");
        }
        return toDTO(pet);
    }

    public List<PetDTO> getPetsByOwnerId(Long id){
        List<Pet> pets= petRepository.getAllByCustomerId(id);
        List<PetDTO> petDTOS= new ArrayList<>();

        for(Pet p: pets){
            petDTOS.add(toDTO(p));
        }
        return petDTOS;
    }
}


















