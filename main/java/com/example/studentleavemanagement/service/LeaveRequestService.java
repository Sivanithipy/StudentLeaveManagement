package com.example.studentleavemanagement.service;

import com.example.studentleavemanagement.entity.LeaveRequest;
import com.example.studentleavemanagement.enums.LeaveStatus;
import com.example.studentleavemanagement.exception.ResourceNotFoundException;
import com.example.studentleavemanagement.repository.LeaveRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveRequestService {

    private final LeaveRequestRepository repository;

    public LeaveRequestService(LeaveRequestRepository repository) {
        this.repository = repository;
    }

    public LeaveRequest applyLeave(LeaveRequest leave) {
        if (leave.getStartDate().isAfter(leave.getEndDate())) {
            throw new RuntimeException("Start date cannot be after end date");
        }
        return repository.save(leave);
    }

    public List<LeaveRequest> getAllLeaves() {
        return repository.findAll();
    }

    public LeaveRequest updateStatus(Long id, LeaveStatus status) {
        LeaveRequest leave = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leave not found"));
        leave.setStatus(status);
        return repository.save(leave);
    }
}
