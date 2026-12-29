package com.batch1.batch1.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name", nullable = false,  length = 100)
    private String Name;
    @Column(name = "branch", nullable = false, length = 100)
    private String branch;
    @Column(name = "salary", nullable = false, length = 100)
    private Double salary;
}
