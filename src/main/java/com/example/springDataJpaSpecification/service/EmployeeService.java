package com.example.springDataJpaSpecification.service;

import com.example.springDataJpaSpecification.model.Employee;
import com.example.springDataJpaSpecification.model.EmployeeFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface EmployeeService {

    Page<Employee> findEmployeeByName(String employeeName, Pageable pageable);

    Page<Employee> findEmployeesByNameContaining(String employeeName, Pageable pageable);

    Page<Employee> findEmployeeByDepartmentName(String departmentName, Pageable pageable);

    Page<Employee> findEmployeesByDepartmentNames(List<String> departmentNames, Pageable pageable);

    Page<Employee> findEmployeeWithoutDepartment(Pageable pageable);

    Page<Employee> findEmployeesBySalaryRange(Double minSalary, Double maxSalary, Pageable pageable);

    Page<Employee> findEmployeesByHireDateAfter(LocalDate date, Pageable pageable);

    Page<Employee> findEmployeesHiredInMonth(int year, int month, Pageable pageable);

    Page<Employee> searchEmployees(EmployeeFilter filter, Pageable pageable);


}
