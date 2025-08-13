package com.employeeManagement.AboutLayersInSpringBoot.controller;

import com.employeeManagement.AboutLayersInSpringBoot.dto.EmployeeDTO;
import com.employeeManagement.AboutLayersInSpringBoot.entity.EmployeeEntity;
import com.employeeManagement.AboutLayersInSpringBoot.repo.EmployeeRepo;
import com.employeeManagement.AboutLayersInSpringBoot.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @GetMapping("/{employeeId}")
    public EmployeeDTO getEmployeeId(@PathVariable Long employeeId){
        return employeeService.getEmployeeId(employeeId) ;
    }

    @GetMapping
    public List<EmployeeDTO> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    @PostMapping
    public EmployeeDTO addNewEmployee(@RequestBody EmployeeDTO inputEmployees){
        return employeeService.addNewEmployee(inputEmployees);
    }

}
