package com.employeeManagement.AboutLayersInSpringBoot.controller;

import com.employeeManagement.AboutLayersInSpringBoot.dto.EmployeeDTO;
import com.employeeManagement.AboutLayersInSpringBoot.entity.EmployeeEntity;
import com.employeeManagement.AboutLayersInSpringBoot.exception.ResourceNotFoundException;
import com.employeeManagement.AboutLayersInSpringBoot.repo.EmployeeRepo;
import com.employeeManagement.AboutLayersInSpringBoot.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeId(@PathVariable Long id){
        Optional<EmployeeDTO> employeeDTO = employeeService.getEmployeeId(id) ;
        return employeeDTO
                .map(employeeDTO1 -> ResponseEntity.ok(employeeDTO1))//200 Ok
                .orElseThrow(() -> new ResourceNotFoundException("Employee Not Found with id"+ id));//404 //Not found

    }

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> addNewEmployee(@RequestBody @Valid EmployeeDTO inputEmployees){
        EmployeeDTO savedEmployee = employeeService.addNewEmployee(inputEmployees);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }
    @PutMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> updateEmployeeById(@RequestBody @Valid EmployeeDTO employeeDTO,@PathVariable Long employeeId){
        return ResponseEntity.ok(employeeService.updateEmployeeById(employeeId, employeeDTO));
    }
    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Boolean> deleteByEmployeeId(@PathVariable Long employeeId){
        boolean gotDeleted = employeeService.deleteByEmployeeId(employeeId);
        if(gotDeleted) return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }
    @PatchMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> updatePartialEmployeeById(@RequestBody Map<String, Object> updates,
                                                 @PathVariable Long employeeId){
        EmployeeDTO employeeDTO = employeeService.updatePartialEmployeeById(employeeId, updates);
        if(employeeDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeDTO);
    }
}
