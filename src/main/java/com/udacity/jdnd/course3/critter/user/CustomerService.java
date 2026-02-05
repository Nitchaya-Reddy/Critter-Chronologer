package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.pet.PetRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.orm.jpa.hibernate.SpringImplicitNamingStrategy;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class CustomerService {
    @Autowired
    private PetRepository petRepository;
    @Autowired
    private CustomerRepository customerRepository;

    public List<CustomerDTO> getAllCustomers(){
        List<Customer> customers=customerRepository.findAll();
        List<CustomerDTO> customerDTOS= new ArrayList<>();

        for(Customer c: customers)
        {
            customerDTOS.add(toDTO(c));
        }

        return  customerDTOS;
    }

    public CustomerDTO getCustomerByPetId(Long petId){
        Pet pet = petRepository.getOne(petId);
        Customer customer= pet.getCustomer();
        return toDTO(customer);
    }

    public CustomerDTO saveCustomer(CustomerDTO  customerDTO){
        Customer customer = new Customer();
        customer.setName(customerDTO.getName());
        customer.setNotes(customerDTO.getNotes());
        customer.setPhoneNumber(customerDTO.getPhoneNumber());

        List<Long> petIds = customerDTO.getPetIds();
        List<Pet> pets = new ArrayList<>();
        if(petIds!=null && !petIds.isEmpty()){
            for(Long petId : petIds){
                pets.add(petRepository.getOne(petId));
            }
        }

        customer.setPets(pets);

        Customer savedCustomer = customerRepository.save(customer);
        return toDTO(savedCustomer);
    }
    private CustomerDTO toDTO(Customer c) {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setId(c.getId());
        customerDTO.setName(c.getName());
        customerDTO.setPhoneNumber(c.getPhoneNumber());
        customerDTO.setNotes(c.getNotes());

        List<Long> petIds= new ArrayList<>();


        for(Pet p: c.getPets())
        {
            petIds.add(p.getId());
        }
        customerDTO.setPetIds(petIds);
        return customerDTO;

    }

}
