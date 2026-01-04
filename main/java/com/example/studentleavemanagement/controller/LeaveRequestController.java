package com.example.studentleavemanagement.controller;

import com.example.studentleavemanagement.entity.LeaveRequest;
import com.example.studentleavemanagement.enums.LeaveStatus;
import com.example.studentleavemanagement.service.LeaveRequestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leaves")
public class LeaveRequestController {

    private final LeaveRequestService service;

    public LeaveRequestController(LeaveRequestService service) {
        this.service = service;
    }

    @PostMapping
    public LeaveRequest applyLeave(@RequestBody LeaveRequest leave) {
        return service.applyLeave(leave);
    }

    @GetMapping
    public List<LeaveRequest> getAllLeaves() {
        return service.getAllLeaves();
    }

    @PutMapping("/{id}")
    public LeaveRequest updateStatus(
            @PathVariable Long id,
            @RequestParam LeaveStatus status) {
        return service.updateStatus(id, status);
    }
}
