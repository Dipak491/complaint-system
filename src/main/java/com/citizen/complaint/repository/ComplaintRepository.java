package com.citizen.complaint.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.citizen.complaint.entity.Complaint;
import com.citizen.complaint.entity.User;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByUser(User user);
}