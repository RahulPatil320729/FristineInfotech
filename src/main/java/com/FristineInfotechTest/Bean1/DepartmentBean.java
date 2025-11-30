package com.FristineInfotechTest.Bean1;

import com.FristineInfotechTest.Entity.Employee;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DepartmentBean {
    private Long id;
    private String departmentName;
    private String location;
    private Employee departmentHead; 

    public DepartmentBean() {}
}
