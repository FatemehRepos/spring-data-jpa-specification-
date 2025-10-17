package com.example.springDataJpaSpecification.service;

import com.example.springDataJpaSpecification.model.Employee;
import com.example.springDataJpaSpecification.model.EmployeeFilter;
import com.example.springDataJpaSpecification.repository.EmployeeRepository;
import com.example.springDataJpaSpecification.repository.EmployeeSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements com.example.springDataJpaSpecification.service.EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public Page<Employee> findEmployeeByName(String employeeName, Pageable pageable) {
        return employeeRepository.findAll(
                EmployeeSpecification.hasName(employeeName),
                pageable);
    }

    @Override
    public Page<Employee> findEmployeesByNameContaining(String term, Pageable pageable) {
        return employeeRepository.findAll(
                EmployeeSpecification.nameContains(term),
                pageable);
    }

    @Override
    public Page<Employee> findEmployeeByDepartmentName(String departmentName, Pageable pageable) {
        // with implicit join
        return employeeRepository.findAll(
                EmployeeSpecification.departmentIsITImplicit(departmentName),
                pageable);

       // with explicit join
        /** return employeeRepository.findAll(
                EmployeeSpecification.departmentIsITExplicit(departmentName),
                pageable);
        */
    }


    @Override
    public Page<Employee> findEmployeesByDepartmentNames(List<String> departmentNames, Pageable pageable) {
        return employeeRepository.findAll(
                EmployeeSpecification.departmentIn(departmentNames),
                pageable);
    }

    @Override
    public Page<Employee> findEmployeeWithoutDepartment(Pageable pageable) {
        return employeeRepository.findAll(
                EmployeeSpecification.departmentIsNull(),
                pageable);
    }

    @Override
    public Page<Employee> findEmployeesBySalaryRange(Double minSalary, Double maxSalary, Pageable pageable) {
        return employeeRepository.findAll(
                EmployeeSpecification.salaryBetween(minSalary, maxSalary),
                pageable);
    }

    @Override
    public Page<Employee> findEmployeesByHireDateAfter(LocalDate date, Pageable pageable) {
        return employeeRepository.findAll(
                EmployeeSpecification.hiredAfter(date),
                pageable);
    }

    @Override
    public Page<Employee> findEmployeesHiredInMonth(int year, int month, Pageable pageable) {
        return employeeRepository.findAll(
                EmployeeSpecification.hiredInMonth(year, month),
                pageable);
    }

    @Override
    public Page<Employee> searchEmployees(EmployeeFilter filter, Pageable pageable) {
        return employeeRepository.findAll(
                EmployeeSpecification.filter(filter),
                pageable);
    }

}
