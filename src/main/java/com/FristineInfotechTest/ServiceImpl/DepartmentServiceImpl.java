package com.FristineInfotechTest.ServiceImpl;

import org.springframework.data.domain.Pageable;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.FristineInfotechTest.Bean1.DepartmentBean;
import com.FristineInfotechTest.Entity.Department;
import com.FristineInfotechTest.Entity.Employee;
import com.FristineInfotechTest.Repository.DepartmentRepo;
import com.FristineInfotechTest.Repository.EmployeeRepo;
import com.FristineInfotechTest.Service.DepartmentService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepo departmentRepo;

    @Autowired
    private EmployeeRepo employeeRepo;

    @Override
    public String saveDepartment(DepartmentBean request) {
        Department department = new Department();
        department.setDepartmentName(request.getDepartmentName());
        department.setLocation(request.getLocation());

        if (request.getDepartmentHead() != null) {
            Employee head = employeeRepo.findById(request.getDepartmentHead().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Employee not found as Head"));
            department.setDepartmentHead(head);
        }

        departmentRepo.save(department);
        return "Department saved successfully";
    }

    @Override
    public Department getById(Long id) {
        return departmentRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));
    }

    @Override
    public String deleteDepartment(Long id) {
        departmentRepo.deleteById(id);
        return "Department deleted successfully";
    }

    @Override
    public String updateDepartment(DepartmentBean reqBean) {
        Optional<Department> departmentOpt = departmentRepo.findById(reqBean.getId());
        if (departmentOpt.isPresent()) {
            Department existing = departmentOpt.get();
            existing.setDepartmentName(reqBean.getDepartmentName());
            existing.setLocation(reqBean.getLocation());

            if (reqBean.getDepartmentHead() != null) {
                Employee head = employeeRepo.findById(reqBean.getDepartmentHead().getId())
                        .orElseThrow(() -> new EntityNotFoundException("Employee not found as Head"));
                existing.setDepartmentHead(head);
            }

            departmentRepo.save(existing);
            return "Department updated successfully";
        } else {
            return "Department not found";
        }
    }

    @Override
    public Page<Department> getAll(Pageable pageable) {
        return departmentRepo.findAll(pageable);
    }

}