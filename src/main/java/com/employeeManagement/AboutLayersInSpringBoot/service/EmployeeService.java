package com.employeeManagement.AboutLayersInSpringBoot.service;

import com.employeeManagement.AboutLayersInSpringBoot.dto.EmployeeDTO;
import com.employeeManagement.AboutLayersInSpringBoot.entity.EmployeeEntity;
import com.employeeManagement.AboutLayersInSpringBoot.repo.EmployeeRepo;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.lang.reflect.Type;
import java.util.List;
import java.util.stream.Collectors;

@Service
//bridge between controller and Repo(Persistance layer)
//entity to dto conversion
public class EmployeeService {

    private final EmployeeRepo employeeRepo;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepo employeeRepo, ModelMapper modelMapper) {
        this.employeeRepo = employeeRepo;
        this.modelMapper = modelMapper;
    }

    public EmployeeDTO getEmployeeId(Long employeeId) {
        EmployeeEntity employeeEntity=employeeRepo.findById(employeeId).orElse(null);
        return modelMapper.map(employeeEntity, EmployeeDTO.class);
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
}
