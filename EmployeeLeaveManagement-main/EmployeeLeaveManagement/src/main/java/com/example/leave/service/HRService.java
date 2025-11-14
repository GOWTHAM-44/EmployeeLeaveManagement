package com.example.leave.service;

import com.example.leave.model.LeaveRequest;
import com.example.leave.repository.LeaveRequestRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HRService {
    private final LeaveRequestRepository leaveRequestRepository;
    public HRService(LeaveRequestRepository leaveRequestRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
    }

    public List<LeaveRequest> getPendingRequests() {
        return leaveRequestRepository.findByStatus("PENDING");
    }

    public LeaveRequest approveRequest(int requestId) {
        LeaveRequest req = leaveRequestRepository.findById(requestId).orElseThrow();
        req.setStatus("APPROVED");
        return leaveRequestRepository.save(req);
    }

    public LeaveRequest rejectRequest(int requestId) {
        LeaveRequest req = leaveRequestRepository.findById(requestId).orElseThrow();
        req.setStatus("REJECTED");
        return leaveRequestRepository.save(req);
    }
}
