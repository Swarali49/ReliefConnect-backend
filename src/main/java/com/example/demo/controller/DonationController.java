package com.example.demo.controller;

import com.example.demo.entity.Donation;
import com.example.demo.entity.DonationStatus;
import com.example.demo.entity.User;
import jakarta.validation.Valid;
import com.example.demo.repository.DonationRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.security.core.Authentication;
import java.util.List;

@RestController
@RequestMapping("/api/donations")
@CrossOrigin(origins = "http://localhost:5173")
public class DonationController {

    private final DonationRepository donationRepository;
    private final UserRepository userRepository;

    public DonationController(DonationRepository donationRepository,
                              UserRepository userRepository) {
        this.donationRepository = donationRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Donation> getAll() {
        return donationRepository.findAllByOrderByIdDesc();
    }

    @GetMapping("/mine")
    public List<Donation> getMine(Authentication authentication) {
        return donationRepository.findByDonorEmailOrderByIdDesc(authentication.getName());
    }

    @GetMapping("/active")
    public List<Donation> getActive() {
        return donationRepository.findByStatusOrderByIdDesc(DonationStatus.PENDING_PICKUP);
    }

    @PostMapping
    public Donation create(@Valid @RequestBody Donation donation, Authentication authentication) {
        User donor = userRepository.findByEmailIgnoreCase(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (donation.getStatus() == null) {
            donation.setStatus(DonationStatus.PENDING_PICKUP);
        }

        donation.setDonorName(donor.getName());
        donation.setDonorEmail(donor.getEmail());

        return donationRepository.save(donation);
    }

    @PutMapping("/{id}")
    public Donation update(@PathVariable Long id,
                           @Valid @RequestBody Donation donation,
                           Authentication authentication) {
        Donation existingDonation = findOwnedDonation(id, authentication.getName());

        existingDonation.setItemName(donation.getItemName().trim());
        existingDonation.setQuantity(donation.getQuantity());
        existingDonation.setCategory(donation.getCategory().trim());

        return donationRepository.save(existingDonation);
    }

    @PatchMapping("/{id}/status")
    public Donation updateStatus(@PathVariable Long id,
                                 @RequestParam DonationStatus status) {
        Donation d = donationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Donation not found"));
        d.setStatus(status);
        return donationRepository.save(d);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, Authentication authentication) {
        Donation donation = findOwnedDonation(id, authentication.getName());
        donationRepository.delete(donation);
    }

    private Donation findOwnedDonation(Long id, String email) {
        Donation donation = donationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Donation not found"));

        if (!donation.getDonorEmail().equalsIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only modify your own donations");
        }

        return donation;
    }
}
