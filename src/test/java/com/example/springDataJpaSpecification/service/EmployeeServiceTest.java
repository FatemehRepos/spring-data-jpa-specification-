package com.example.springDataJpaSpecification.service;

import com.example.springDataJpaSpecification.model.Employee;
import com.example.springDataJpaSpecification.model.EmployeeFilter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
public class EmployeeServiceTest {

    @Autowired
    private EmployeeService employeeService;

    @Test
    public void findEmployeeByName() {
        Page<Employee> employees = employeeService.findEmployeeByName(
                "Ali Rezaei", getPageableInstance());
        printResult(employees);
        assertEquals(1, employees.getTotalElements());
        assertEquals("Ali Rezaei", employees.getContent().getFirst().getName());
    }

    @Test
    public void findEmployeeByNameContaining() {
        Page<Employee> employees = employeeService.findEmployeesByNameContaining(
                "ali", getPageableInstance());
        printResult(employees);
        assertEquals(2, employees.getTotalElements());
    }

    @Test
    public void findEmployeeByDepartments() {
        Page<Employee> employees = employeeService.findEmployeesByDepartmentNames(
                List.of("IT", "HR"), getPageableInstance());
        printResult(employees);
        assertEquals(4, employees.getTotalElements());
    }

    @Test
    public void findEmployeeWithoutDepartment() {
        Page<Employee> employees = employeeService.findEmployeeWithoutDepartment(getPageableInstance());
        printResult(employees);
        assertEquals(1, employees.getTotalElements());
    }

    @Test
    public void findEmployeeBySalaryInRange() {
        Page<Employee> employees = employeeService.findEmployeesBySalaryRange(
                5000.0, 12000.0, getPageableInstance());
        printResult(employees);
        assertEquals(6, employees.getTotalElements());
    }

    @Test
    public void findEmployeesByHireDateAfter() {
        Page<Employee> employees = employeeService.findEmployeesByHireDateAfter(
                LocalDate.now().minusDays(4), getPageableInstance());
        printResult(employees);
        assertEquals(4, employees.getTotalElements());
    }

    @Test
    public void findEmployeesHiredInMonth() {
        Page<Employee> employees = employeeService.findEmployeesHiredInMonth(
                2025, 7, getPageableInstance());
        printResult(employees);
        assertEquals(2, employees.getTotalElements());
    }

    @Test
    public void searchEmployees() {
        EmployeeFilter filter = getEmployeeFilterInstance("ali", List.of("IT"), null, null);
        Page<Employee> employees = employeeService.searchEmployees(filter, getPageableInstance());
        printResult(employees);
        assertTrue(employees.getContent().stream()
                .allMatch(emp -> emp.getName().contains("Ali")));
    }

    @Test
    public void searchEmployees_WithSalary() {
        EmployeeFilter filter = getEmployeeFilterInstance("sara", Collections.emptyList(), 5000.00, null);
        Page<Employee> employees = employeeService.searchEmployees(filter, getPageableInstance());
        printResult(employees);
        assertTrue(employees.getContent().stream()
                .allMatch(emp -> emp.getName().contains("sara")));
    }

    @Test
    public void searchEmployees_WithHireDate() {
        EmployeeFilter filter = getEmployeeFilterInstance(
                null, List.of("IT"), null, LocalDate.now().minusDays(3));
        Page<Employee> employees = employeeService.searchEmployees(filter, getPageableInstance());
        printResult(employees);
        assertFalse(employees.getContent().stream()
                .allMatch(emp -> emp.getName().contains("Mahdi")));
    }

    private Pageable getPageableInstance() {
        return PageRequest.of(0, 10);
    }

    private EmployeeFilter getEmployeeFilterInstance(String name, List<String> departments, Double salary, LocalDate hireDate) {
        return EmployeeFilter.builder()
                .name(name)
                .departments(departments)
                .minSalary(salary)
                .hiredAfter(hireDate)
                .build();
    }

    private void printResult(Page<Employee> employees) {
        employees.getContent()
                .forEach(employee -> System.out.println(employee.toString()));
    }

}
