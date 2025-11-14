package com.example.leave.controller;

import com.example.leave.model.Employee;
import com.example.leave.model.LeaveRequest;
import com.example.leave.repository.EmployeeRepository;
import com.example.leave.service.HRService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;
import java.util.List;

@Controller
public class HRController {

    private final HRService hrService;
    private final EmployeeRepository employeeRepository;

    public HRController(HRService hrService, EmployeeRepository employeeRepository) {
        this.hrService = hrService;
        this.employeeRepository = employeeRepository;
    }

    // ⭐ Correct HR login page
    @GetMapping("/hr-login")
    public String loginPage() {
        return "hrLogin.html";   // FIXED FILENAME
    }

    // ⭐ Correct HR login POST + redirect
    @PostMapping("/hr-login")
    public RedirectView login(@RequestParam String email, @RequestParam String password) {
        Employee hr = employeeRepository.findByEmailAndPassword(email, password).orElse(null);

        if (hr != null && hr.getRole().equals("HR")) {
            return new RedirectView("/hrHome.html?hrId=" + hr.getId()); // FIXED REDIRECT
        }

        return new RedirectView("/hr-login");
    }

    // ⭐ HR API: Pending requests
    @GetMapping("/hr/pending-requests")
    @ResponseBody
    public List<LeaveRequest> getPendingRequests() {
        return hrService.getPendingRequests();
    }

    // ⭐ Approve request
    @GetMapping("/hr/approve/{id}")
    @ResponseBody
    public String approve(@PathVariable int id) {
        hrService.approveRequest(id);
        return "success";
    }

    // ⭐ Reject request
    @GetMapping("/hr/reject/{id}")
    @ResponseBody
    public String reject(@PathVariable int id) {
        hrService.rejectRequest(id);
        return "success";
    }
}
 