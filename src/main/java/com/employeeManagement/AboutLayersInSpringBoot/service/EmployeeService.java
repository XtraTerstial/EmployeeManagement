package com.employeeManagement.AboutLayersInSpringBoot.service;

import com.employeeManagement.AboutLayersInSpringBoot.dto.EmployeeDTO;
import com.employeeManagement.AboutLayersInSpringBoot.entity.EmployeeEntity;
import com.employeeManagement.AboutLayersInSpringBoot.exception.ResourceNotFoundException;
import com.employeeManagement.AboutLayersInSpringBoot.repo.EmployeeRepo;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
//bridge between controller and Repo(Persistence layer)
//entity to dto conversion
public class EmployeeService {

    private final EmployeeRepo employeeRepo;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepo employeeRepo, ModelMapper modelMapper) {
        this.employeeRepo = employeeRepo;
        this.modelMapper = modelMapper;
    }

    public Optional<EmployeeDTO> getEmployeeId(Long employeeId) {
        Optional<EmployeeEntity> employeeEntity=employeeRepo.findById(employeeId);
        return employeeEntity.map(employeeEntity1 -> modelMapper.map(employeeEntity, EmployeeDTO.class));
    }


    public List<EmployeeDTO> getAllEmployees() {
      List<EmployeeEntity> employeeEntities = employeeRepo.findAll();
      return employeeEntities
              .stream()
              .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class))
              .collect(Collectors.toList());
    }

    public EmployeeDTO addNewEmployee(EmployeeDTO inputEmployees) {
        EmployeeEntity toSaveEntity = modelMapper.map(inputEmployees, EmployeeEntity.class);
        EmployeeEntity savedEmployeeEntity = employeeRepo.save(toSaveEntity);
        return modelMapper.map(savedEmployeeEntity, EmployeeDTO.class);
    }
    //Check in the DB if the id given is already present or not:>
    /*Case 1: if present -> update the details given
    Case 2: if notPresent -> create new emp by that Id*/
    public EmployeeDTO updateEmployeeById(Long employeeId, EmployeeDTO employeeDTO) {
        isExistsByEmployeeId(employeeId);
        EmployeeEntity existingEmployee = employeeRepo.findById(employeeId).get();
        // Temporarily store the ID
        Long id = existingEmployee.getId();
        modelMapper.map(employeeDTO, existingEmployee);
        // Set the ID back to its original value after mapping
        existingEmployee.setId(id);
        EmployeeEntity savedEmployeeEntity = employeeRepo.save(existingEmployee);
        return modelMapper.map(savedEmployeeEntity, EmployeeDTO.class);
    }
    //helper method for Delete and PATCH
    public void isExistsByEmployeeId(Long employeeId){
        boolean exists = employeeRepo.existsById(employeeId);
        if(!exists) throw new ResourceNotFoundException("Employee Not Found with id:"+employeeId);
    }
    public boolean deleteByEmployeeId(Long employeeId) {
        isExistsByEmployeeId(employeeId);
        employeeRepo.deleteById(employeeId);
        return true;
    }

    public EmployeeDTO updatePartialEmployeeById(Long employeeId, Map<String, Object> updates) {
        isExistsByEmployeeId(employeeId);
        // 1. SAFE & EFFICIENT FETCH: Find the employee in one step.
        // Throws an exception if not found, which is the correct behavior.
        EmployeeEntity employeeEntity = employeeRepo.findById(employeeId).get();
        // 2. APPLY UPDATES WITH REFLECTION
        updates.forEach((field, value) -> {
            // Use the recommended, non-deprecated method
            Field fieldToBeUpdated = ReflectionUtils.findRequiredField(EmployeeEntity.class, field);
            // IMPORTANT: Check if the field exists in your entity to prevent NullPointerExceptions
            if (fieldToBeUpdated != null) {
                fieldToBeUpdated.setAccessible(true);
                // This is where type conversion might be needed for complex fields like dates
                ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);
            }
        });
        // 3. SAVE the entity with its updated fields
        EmployeeEntity savedEntity = employeeRepo.save(employeeEntity);
        // 4. FIX: Map the SAVED ENTITY object, not the repository, back to a DTO
        return modelMapper.map(savedEntity, EmployeeDTO.class);
    }
    /*public EmployeeDTO updatePartialEmployeeById(Long employeeId, Map<String, Object> updates) {
        boolean exists = isExistsByEmployeeId(employeeId);
        if(!exists) return null;
        EmployeeEntity employeeEntity = employeeRepo.findById(employeeId).get();
        updates.forEach((field, value)->{
            Field fieldToBeUpdated = ReflectionUtils.findRequiredField(EmployeeEntity.class, field);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);
        });
        employeeRepo.save(employeeEntity);
        return modelMapper.map(employeeRepo, EmployeeDTO.class);
    }*/
}
