package com.FristineInfotechTest.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.FristineInfotechTest.Entity.LeaveRequest;

public interface LeaveRequestRepo extends JpaRepository<LeaveRequest, Long> {
}
