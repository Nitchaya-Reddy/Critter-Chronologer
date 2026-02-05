package com.udacity.jdnd.course3.critter.user;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;


    public EmployeeDTO svaeEmployee(EmployeeDTO employeeDTO){
        Employee employee=new Employee();
        employee.setName(employeeDTO.getName());
        employee.setAvailDay(employeeDTO.getDaysAvailable());
        employee.setSkills(employeeDTO.getSkills());
        employee.setId(employeeDTO.getId());

        return toDTO(employeeRepository.save(employee));
    }

    private EmployeeDTO toDTO(Employee employee) {
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setId(employee.getId());
        employeeDTO.setName(employee.getName());
        employeeDTO.setSkills(employee.getSkills());
        employeeDTO.setDaysAvailable(employee.getAvailDay());
        return employeeDTO;

    }

    public EmployeeDTO getEmployeeById(Long employeeId){
        return toDTO(employeeRepository.getOne(employeeId));
    }


    public void setEmployeeAvailability(Set<DayOfWeek> days, Long employeeId){
        Employee employee = employeeRepository.getOne(employeeId);
        employee.setAvailDay(days);
        employeeRepository.save(employee);
    }

    public List<EmployeeDTO> getEmployeeForService(LocalDate date, Set<EmployeeSkill> skills){
        DayOfWeek req = date.getDayOfWeek();
        List<Employee> availableEmployees= employeeRepository.getAllByAvailDay(req);
        List<Employee> matchingEmployees= new ArrayList<>();

        for(Employee e: availableEmployees){
            if(e.getSkills().containsAll(skills)){
                matchingEmployees.add(e);
            }
        }
        List<EmployeeDTO> result = new ArrayList<>();
        for(Employee e: matchingEmployees){
            result.add(toDTO(e));
        }
        return  result;
    }











}
