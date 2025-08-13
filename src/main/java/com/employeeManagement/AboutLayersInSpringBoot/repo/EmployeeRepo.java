package com.employeeManagement.AboutLayersInSpringBoot.repo;

import com.employeeManagement.AboutLayersInSpringBoot.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Why repo is interface :>
 /*In Spring Boot, repositories are defined as
interfaces primarily to leverage the power
of Spring Data JPA and its features,
which are built upon the principles of abstraction and dependency injection.*/
@Repository
public interface EmployeeRepo extends JpaRepository<EmployeeEntity, Long> {

}
