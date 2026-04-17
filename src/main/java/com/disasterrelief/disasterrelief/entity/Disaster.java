package com.disasterrelief.disasterrelief.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "disasters")
@Data
public class Disaster {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long disasterId;

    private String type; // Flood, Fire, Earthquake
    private String location;
    private String description;
    private String status; // Active, Resolved
}