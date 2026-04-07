package com.example.demo.controller;

import com.example.demo.entity.Donation;
import com.example.demo.entity.DonationStatus;
import com.example.demo.repository.DonationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donations")
@CrossOrigin(origins = "*")
public class DonationController {

    private final DonationRepository donationRepository;

    public DonationController(DonationRepository donationRepository) {
        this.donationRepository = donationRepository;
    }

    // Get all donations
    @GetMapping
    public List<Donation> getAll() {
        return donationRepository.findAll();
    }

    // Get active (pending pickup) donations
    @GetMapping("/active")
    public List<Donation> getActive() {
        return donationRepository.findByStatus(DonationStatus.PENDING_PICKUP);
    }

    // Create a new donation
    @PostMapping
    public Donation create(@RequestBody Donation donation) {
        if (donation.getStatus() == null) {
            donation.setStatus(DonationStatus.PENDING_PICKUP);
        }
        return donationRepository.save(donation);
    }

    // Update status (e.g. Picked_Up, Delivered)
    @PatchMapping("/{id}/status")
    public Donation updateStatus(@PathVariable Long id,
                                 @RequestParam DonationStatus status) {
        Donation d = donationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Donation not found"));
        d.setStatus(status);
        return donationRepository.save(d);
    }
}