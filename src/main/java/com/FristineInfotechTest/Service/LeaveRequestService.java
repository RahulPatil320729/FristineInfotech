package com.FristineInfotechTest.Service;

import java.util.List;

import com.FristineInfotechTest.Entity.LeaveRequest;

public interface LeaveRequestService {

    LeaveRequest saveLeaveRequest(LeaveRequest leaveRequest);

    List<LeaveRequest> getAllLeaveRequests();

    LeaveRequest getLeaveRequestById(Long id);

    LeaveRequest updateLeaveRequest(Long id, LeaveRequest leaveRequestDetails);

    void deleteLeaveRequest(Long id);
}
