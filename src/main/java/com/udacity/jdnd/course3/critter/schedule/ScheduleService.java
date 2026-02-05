package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.pet.PetDTO;
import com.udacity.jdnd.course3.critter.pet.PetRepository;
import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import com.udacity.jdnd.course3.critter.user.Employee;
import com.udacity.jdnd.course3.critter.user.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class ScheduleService {

    @Autowired
    private   PetRepository petRepository;
    @Autowired
    private  CustomerRepository customerRepository;

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private ScheduleRepository scheduleRepository;


    private ScheduleDTO toDTO(Schedule schedule){
        ScheduleDTO scheduleDTO = new ScheduleDTO();
        scheduleDTO.setId(schedule.getId());
        scheduleDTO.setDate(schedule.getDate());
        scheduleDTO.setActivities(schedule.getActivities());

        List<Long> employeeIds = new ArrayList<>();

        for(Employee e: schedule.getEmployees()){
            employeeIds.add(e.getId());
        }
        scheduleDTO.setEmployeeIds(employeeIds);

        List<Long> petIds = new ArrayList<>();

        for(Pet e: schedule.getPets()){
            petIds.add(e.getId());
        }
        scheduleDTO.setPetIds(petIds);

        return scheduleDTO;


    }



    public ScheduleDTO saveSchedule(ScheduleDTO scheduleDTO){
        Schedule schedule = new Schedule();
        schedule.setActivities(scheduleDTO.getActivities());
        schedule.setDate(scheduleDTO.getDate());

        List<Employee> employees = employeeRepository.findAllById(scheduleDTO.getEmployeeIds());
        List<Pet> pets= petRepository.findAllById(scheduleDTO.getPetIds());
        schedule.setPets(pets);
        schedule.setEmployees(employees);

        return toDTO(scheduleRepository.save(schedule));

    }

    public List<ScheduleDTO> getAllSchedules(){
        List<Schedule> schedules= scheduleRepository.findAll();
        List<ScheduleDTO> result = new ArrayList<>();
        for(Schedule schedule: schedules){
            result.add(toDTO(schedule));
        }
        return result;
    }

    public List<ScheduleDTO> getAllSchdulesForEmployee(Long employeeId){
        Employee employee = employeeRepository.getOne(employeeId);
        List<Schedule> schedules= scheduleRepository.getAllByEmployeesContains(employee);
        List<ScheduleDTO> result = new ArrayList<>();

        for(Schedule s: schedules){
            result.add(toDTO(s));
        }
        return  result;
    }

    public List<ScheduleDTO> getAllSchdulesForPet(Long employeeId){
        Pet pet = petRepository.getOne(employeeId);
        List<Schedule> schedules= scheduleRepository.getAllByPetsContains(pet);
        List<ScheduleDTO> result = new ArrayList<>();

        for(Schedule s: schedules){
            result.add(toDTO(s));
        }
        return  result;
    }

    public List<ScheduleDTO> getAllSchdulesForCustomer(Long employeeId){
        Customer customer = customerRepository.getOne(employeeId);
        List<Schedule> schedules= scheduleRepository.getAllByPetsIn(customer.getPets());
        List<ScheduleDTO> result = new ArrayList<>();

        for(Schedule s: schedules){
            result.add(toDTO(s));
        }
        return  result;
    }
}
