package com.disasterrelief.disasterrelief.service;

import com.disasterrelief.disasterrelief.entity.Citizen;
import com.disasterrelief.disasterrelief.entity.User;
import com.disasterrelief.disasterrelief.repository.CitizenRepository;
import com.disasterrelief.disasterrelief.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CitizenService {

    @Autowired
    private CitizenRepository citizenRepository;

    @Autowired
    private UserRepository userRepository;

    // This method handles the registration and linking
    public Citizen registerCitizen(Citizen citizen, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        if (citizenRepository.findByUser_UserId(userId).isPresent()) {
            throw new RuntimeException("Error: A citizen profile already exists for this User.");
        }

        citizen.setUser(user);
        return citizenRepository.save(citizen);
    }

    // This method allows fetching a profile by the associated User ID
    public Optional<Citizen> getProfileByUserId(Long userId) {
        return citizenRepository.findByUser_UserId(userId);
    }
}