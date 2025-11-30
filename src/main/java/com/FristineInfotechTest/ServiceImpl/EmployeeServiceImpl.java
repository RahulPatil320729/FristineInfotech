package com.FristineInfotechTest.ServiceImpl;

import java.time.LocalDate;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.FristineInfotechTest.Bean1.EmployeeBean;
import com.FristineInfotechTest.Entity.Department;
import com.FristineInfotechTest.Entity.Employee;
import com.FristineInfotechTest.Repository.DepartmentRepo;
import com.FristineInfotechTest.Repository.EmployeeRepo;
import com.FristineInfotechTest.Service.EmployeeService;

import jakarta.persistence.EntityNotFoundException;
import static com.FristineInfotechTest.Spec.EmployeeSpecifications.*;



@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private DepartmentRepo departmentRepo;

    public String saveEmployee(EmployeeBean request) {
        Department department = departmentRepo.findById(request.getDepartment().getId())
                .orElseThrow(() -> new EntityNotFoundException("Department not found"));

        Employee employee = new Employee();
        employee.setEmployeeName(request.getEmployeeName());
        employee.setEmployeeId(request.getEmployeeId());
        employee.setEmail(request.getEmail());
        employee.setContactNumber(request.getContactNumber());
        employee.setJoiningDate(request.getJoiningDate());
        employee.setDepartment(department);

        if (request.getReportingManager() != null) {
            Employee manager = employeeRepo.findById(request.getReportingManager().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Manager not found"));
            employee.setReportingManager(manager);
        }

        employeeRepo.save(employee);
        return "Employee saved successfully";
    }

    public Employee getById(Long id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + id));
    }

    public String deleteEmployee(Long id) {
        employeeRepo.deleteById(id);
        return "Employee deleted successfully";
    }

    public String updateEmployee(EmployeeBean reqBean) {
        Optional<Employee> employeeOpt = employeeRepo.findById(reqBean.getId());
        if (employeeOpt.isPresent()) {
            Employee existing = employeeOpt.get();
            existing.setEmployeeName(reqBean.getEmployeeName());
            existing.setEmployeeId(reqBean.getEmployeeId());
            existing.setEmail(reqBean.getEmail());
            existing.setContactNumber(reqBean.getContactNumber());
            existing.setJoiningDate(reqBean.getJoiningDate());

            if (reqBean.getDepartment() != null) {
                Department department = departmentRepo.findById(reqBean.getDepartment().getId())
                        .orElseThrow(() -> new EntityNotFoundException("Department not found"));
                existing.setDepartment(department);
            }

            if (reqBean.getReportingManager() != null) {
                Employee manager = employeeRepo.findById(reqBean.getReportingManager().getId())
                        .orElseThrow(() -> new EntityNotFoundException("Manager not found"));
                existing.setReportingManager(manager);
            }

            employeeRepo.save(existing);
            return "Employee updated successfully";
        } else {
            return "Employee not found";
        }
    }

    @Override
    public Page<Employee> getAll(Pageable pageable) {
        return employeeRepo.findAll(pageable);
    }
    
    @Override
    public Page<Employee> getReport(Long departmentId, LocalDate fromDate, LocalDate toDate, Pageable pageable) {
        Specification<Employee> spec = Specification
                .where(byDepartmentId(departmentId))
                .and(joinedOnOrAfter(fromDate))
                .and(joinedOnOrBefore(toDate));

        return employeeRepo.findAll(spec, pageable);
    }
    
    
}
