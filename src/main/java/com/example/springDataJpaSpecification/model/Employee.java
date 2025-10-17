package com.example.springDataJpaSpecification.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Setter
@Getter
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private String name;
    private int age;
    private Double salary;
    private LocalDate hireDate;

    @ManyToOne(fetch = FetchType.EAGER)
    private Department department;

    public String toString() {
        return """
                Employee {
                id = %d ,
                name = %s ,
                age = %d ,
                salary = %.2f ,
                hireDate = %s ,
                department = %s
                };
                """.formatted(id, name, age, salary, hireDate.toString(), department.getName());
    }

}
