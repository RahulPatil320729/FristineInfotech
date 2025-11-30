package com.FristineInfotechTest.Service;

import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

import org.springframework.data.domain.Page;

import com.FristineInfotechTest.Bean1.EmployeeBean;
import com.FristineInfotechTest.Entity.Employee;

public interface EmployeeService {

	String saveEmployee(EmployeeBean request);

	Employee getById(Long id);

	String deleteEmployee(Long id);

	String updateEmployee(EmployeeBean reqBean);

	Page<Employee> getAll(Pageable pageable);

	Page<Employee> getReport(Long departmentId, LocalDate fromDate, LocalDate toDate, Pageable pageable);

}
