package com.FristineInfotechTest.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
public class Employee {

	    public Employee() {}

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String employeeName;
	    private String employeeId;
	    private String email;
	    private String contactNumber;
	    private LocalDate joiningDate;

	    @ManyToOne(fetch = FetchType.EAGER)
	    @JoinColumn(name = "department_id")
	    private Department department;

	    @ManyToOne
	    @JoinColumn(name = "manager_id")
	    private Employee reportingManager;
	}