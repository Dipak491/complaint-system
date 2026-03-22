package com.citizen.complaint.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.citizen.complaint.entity.Complaint;
import com.citizen.complaint.entity.User;
import com.citizen.complaint.repository.ComplaintRepository;
import com.citizen.complaint.repository.UserRepository;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final UserRepository userRepository;

    public ComplaintService(ComplaintRepository complaintRepository, UserRepository userRepository) {
        this.complaintRepository = complaintRepository;
        this.userRepository = userRepository;
    }

    // ✅ Citizen - Create complaint
    public Complaint createComplaint(Complaint complaint, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        complaint.setUser(user);
        complaint.setStatus("PENDING");
        return complaintRepository.save(complaint);
    }

    // ✅ Citizen - Get own complaints
    public List<Complaint> getMyComplaints(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return complaintRepository.findByUser(user);
    }

    // ✅ Admin - Get ALL complaints
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    // ✅ Admin - Get complaint by ID
    public Complaint getComplaintById(Long id) {
        return complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found with id: " + id));
    }

    // ✅ Admin - Update complaint status
    public Complaint updateStatus(Long id, String status) {
        Complaint complaint = getComplaintById(id);
        complaint.setStatus(status);
        return complaintRepository.save(complaint);
    }

    // ✅ Admin - Delete complaint
    public void deleteComplaint(Long id) {
        Complaint complaint = getComplaintById(id);
        complaintRepository.delete(complaint);
    }
}