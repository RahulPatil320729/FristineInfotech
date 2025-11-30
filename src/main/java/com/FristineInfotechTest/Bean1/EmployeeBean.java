package com.FristineInfotechTest.Bean1;


import java.time.LocalDate;

import com.FristineInfotechTest.Entity.Department;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EmployeeBean {
    private Long id;
    private String employeeName;
    private String employeeId;
    private String email;
    private String contactNumber;
    private LocalDate joiningDate;

    private Department department;  
    private EmployeeBean reportingManager; 

    public EmployeeBean() {}
}