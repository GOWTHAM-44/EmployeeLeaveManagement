package com.example.leave.controller;

import com.example.leave.model.LeaveRequest;
import com.example.leave.model.Employee;
import com.example.leave.repository.EmployeeRepository;
import com.example.leave.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;
import java.util.List;

@Controller
public class EmployeeController {
    private final EmployeeService employeeService;
    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeService employeeService, EmployeeRepository employeeRepository) {
        this.employeeService = employeeService;
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/employee-login")
    public String loginPage() { return "employeeLogin.html"; }

    @PostMapping("/employee-login")
    public RedirectView login(@RequestParam String email, @RequestParam String password) {
        Employee emp = employeeRepository.findByEmailAndPassword(email, password).orElse(null);
        if (emp != null && emp.getRole().equals("EMPLOYEE")) {
            return new RedirectView("/employeeHome.html?empId=" + emp.getId());

        }
        return new RedirectView("/employee-login");
    }

    @PostMapping("/employee/request-leave")
    public RedirectView requestLeave(@RequestParam int employeeId,
                                     @RequestParam String startDate,
                                     @RequestParam String endDate,
                                     @RequestParam String reason) {
        LeaveRequest req = new LeaveRequest();
        req.setEmployeeId(employeeId);
        req.setStartDate(java.time.LocalDate.parse(startDate));
        req.setEndDate(java.time.LocalDate.parse(endDate));
        req.setReason(reason);
        employeeService.sendLeaveRequest(req);
        return new RedirectView("/employeeHome.html?empId=" + employeeId);
    }

    @GetMapping("/employee/requests/{employeeId}")
    @ResponseBody
    public List<LeaveRequest> getEmployeeRequests(@PathVariable int employeeId) {
        return employeeService.getMyRequests(employeeId);
    }
}
