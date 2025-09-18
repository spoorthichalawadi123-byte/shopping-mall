package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Find employees by role (e.g. "Manager")
    List<Employee> findByRole(String role);

    // Find employees belonging to a particular Shop
    List<Employee> findByShopId(Long shopId);

    // Find employee by email (unique field)
    Employee findByEmail(String email);
}
