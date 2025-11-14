package com.example.leave.service;

import com.example.leave.model.LeaveRequest;
import com.example.leave.repository.LeaveRequestRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final LeaveRequestRepository leaveRequestRepository;
    public EmployeeService(LeaveRequestRepository leaveRequestRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
    }

    public LeaveRequest sendLeaveRequest(LeaveRequest request) {
        return leaveRequestRepository.save(request);
    }

    public List<LeaveRequest> getMyRequests(int employeeId) {
        return leaveRequestRepository.findByEmployeeId(employeeId);
    }
}
