package com.example.springDataJpaSpecification.model;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Builder
public class EmployeeFilter {

    private String name;
    private List<String> departments;
    private Double minSalary;
    private Double maxSalary;
    private LocalDate hiredAfter;

}
