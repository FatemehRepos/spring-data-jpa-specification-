package com.example.springDataJpaSpecification.repository;

import com.example.springDataJpaSpecification.model.Department;
import com.example.springDataJpaSpecification.model.Employee;
import com.example.springDataJpaSpecification.model.EmployeeFilter;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeSpecification {

    public static Specification<Employee> filter(EmployeeFilter filter) {
        return getSpecifications(filter).stream()
                .reduce(Specification::and)
                .orElse((root, query, builder) -> builder.conjunction());

        /**
         *Specification<Employee> spec = null;
         * for (Specification<Employee> s : getSpecifications(employeeFilter)) {
         *     if (spec == null) {
         *         spec = s;
         *     } else {
         *         spec = spec.and(s);
         *     }
         * }
         * if (spec == null) {
         *     spec = (root, query, builder) -> builder.conjunction();
         * }
         * return spec;
         */
    }

    private static List<Specification<Employee>> getSpecifications(EmployeeFilter filter) {
        List<Specification<Employee>> specificationList = new ArrayList<>();
        if (filter.getName() != null) specificationList.add(nameContains(filter.getName()));
        if (!filter.getDepartments().isEmpty()) specificationList.add(departmentIn(filter.getDepartments()));
        if (filter.getMinSalary() != null) specificationList.add(salaryGreaterThan(filter.getMinSalary()));
        return specificationList;
    }

    public static Specification<Employee> hasName(String employeeName) {
        return (root, query, builder) ->
                builder.equal(root.get("name"), employeeName);
    }

    public static Specification<Employee> nameContains(String term) {
        return (root, query, builder) ->
                builder.like(builder.lower(root.get("name")), String.format("%s%s%s", "%", term, "%"));
    }

    public static Specification<Employee> departmentIsITImplicit(String departmentName) {
        return (root, query, cb) ->
                cb.equal(root.get("department").get("name"), departmentName);
    }

    public static Specification<Employee> departmentIsITExplicit(String departmentName) {
        return (root, query, cb) -> {
            Join<Employee, Department> dept = root.join("department", JoinType.LEFT);
            return cb.equal(dept.get("name"), departmentName);
        };
    }

    public static Specification<Employee> departmentIn(List<String> departmentNames) {
        return (root, query, cb) ->
                root.get("department").get("name").in(departmentNames);
    }

    public static Specification<Employee> departmentIsNull() {
        return (root, query, cb) ->
                cb.isNull(root.get("department"));
    }

    public static Specification<Employee> salaryBetween(Double min, Double max) {
        return (root, query, cb) ->
                cb.between(root.get("salary"), min, max);
    }

    public static Specification<Employee> salaryGreaterThan(Double min) {
        return (root, query, cb) ->
                cb.greaterThan(root.get("salary"), min);
    }

    public static Specification<Employee> hiredAfter(LocalDate date) {
        return (root, query, cb) ->
                cb.greaterThan(root.get("hireDate"), date);
    }

    public static Specification<Employee> hiredInMonth(int year, int month) {
        return (root, query, cb) -> {
            Expression<Integer> hireYear = cb.function("year", Integer.class, root.get("hireDate"));
            Expression<Integer> hireMonth = cb.function("month", Integer.class, root.get("hireDate"));
            return cb.and(
                    cb.equal(hireYear, year),
                    cb.equal(hireMonth, month)
            );
        };
    }

}
