package com.FristineInfotechTest.Controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.FristineInfotechTest.Bean1.EmployeeBean;
import com.FristineInfotechTest.Entity.Employee;
import com.FristineInfotechTest.Service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/employees")
    public String saveEmployee(@RequestBody EmployeeBean request) {
        return employeeService.saveEmployee(request);
    }

    @GetMapping("/employees/{id}")
    public Employee getById(@PathVariable Long id) {
        return employeeService.getById(id);
    }

    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        return employeeService.deleteEmployee(id);
    }

    @PutMapping("/employees/{id}")
    public String updateEmployee(@PathVariable Long id, @RequestBody EmployeeBean reqBean) {
        reqBean.setId(id);
        return employeeService.updateEmployee(reqBean);
    }

    @GetMapping("/employees")
    public ResponseEntity<Page<Employee>> getEmployees(@RequestParam(defaultValue = "0") int page) {
        PageRequest request = PageRequest.of(page, 10);
        return ResponseEntity.ok(employeeService.getAll(request));
    }
       
    @GetMapping("/employees/report")
    public ResponseEntity<Page<Employee>> getEmployeeReport(
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        if (fromDate != null && toDate != null && fromDate.isAfter(toDate)) {
            return ResponseEntity.badRequest().build();
        }

        PageRequest pageable = PageRequest.of(page, size);
        Page<Employee> result = employeeService.getReport(departmentId, fromDate, toDate, pageable);
        return ResponseEntity.ok(result);
    }

    
    
}