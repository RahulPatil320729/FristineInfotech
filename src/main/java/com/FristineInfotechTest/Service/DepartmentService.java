package com.FristineInfotechTest.Service;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import com.FristineInfotechTest.Bean1.DepartmentBean;
import com.FristineInfotechTest.Entity.Department;

public interface DepartmentService {
	
	String saveDepartment(DepartmentBean request);
    Department getById(Long id);
    String deleteDepartment(Long id);
    String updateDepartment(DepartmentBean reqBean);
    Page<Department> getAll(Pageable pageable);

}
