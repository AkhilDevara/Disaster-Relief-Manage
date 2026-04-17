package com.disasterrelief.disasterrelief.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "citizens")
@Data
public class Citizen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long citizenId;

    private String address;
    private String dob;
    private String gender;
    private String status; // "Safe", "In Danger", etc.

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "userId")
    private User user; // This links the Citizen to a specific User account
}