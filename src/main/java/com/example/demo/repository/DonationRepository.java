package com.example.demo.repository;

import com.example.demo.entity.Donation;
import com.example.demo.entity.DonationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DonationRepository extends JpaRepository<Donation, Long> {

    List<Donation> findAllByOrderByIdDesc();

    List<Donation> findByStatusOrderByIdDesc(DonationStatus status);

    List<Donation> findByDonorEmailOrderByIdDesc(String donorEmail);
}
