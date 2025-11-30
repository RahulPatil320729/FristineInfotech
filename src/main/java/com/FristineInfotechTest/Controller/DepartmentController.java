package com.FristineInfotechTest.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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

import com.FristineInfotechTest.Bean1.DepartmentBean;
import com.FristineInfotechTest.Entity.Department;
import com.FristineInfotechTest.Service.DepartmentService;

@RestController
@RequestMapping("/api")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping("/departments")
    public String saveDepartment(@RequestBody DepartmentBean request) {
        return departmentService.saveDepartment(request);
    }

    @GetMapping("/departments/{id}")
    public Department getById(@PathVariable Long id) {
        return departmentService.getById(id);
    }

    @DeleteMapping("/departments/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        return departmentService.deleteDepartment(id);
    }

    @PutMapping("/departments/{id}")
    public String updateDepartment(@PathVariable Long id, @RequestBody DepartmentBean reqBean) {
        reqBean.setId(id);
        return departmentService.updateDepartment(reqBean);
    }

    @GetMapping("/departments")
    public ResponseEntity<Page<Department>> getDepartments(@RequestParam(defaultValue = "0") int page) {
        PageRequest request = PageRequest.of(page, 10);
        return ResponseEntity.ok(departmentService.getAll(request));
    }
}
