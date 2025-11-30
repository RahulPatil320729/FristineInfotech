package com.FristineInfotechTest.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.FristineInfotechTest.Entity.Department;

public interface DepartmentRepo extends JpaRepository<Department, Long> {

}
