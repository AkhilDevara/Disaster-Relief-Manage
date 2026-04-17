package com.disasterrelief.disasterrelief.controller;

import com.disasterrelief.disasterrelief.entity.Disaster;
import com.disasterrelief.disasterrelief.service.DisasterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/disasters")
@RequiredArgsConstructor
public class DisasterController {

    private final DisasterService disasterService;

    // Anyone with a valid token can see all disasters
    @GetMapping("/all")
    public ResponseEntity<List<Disaster>> getAllDisasters() {
        return ResponseEntity.ok(disasterService.getAllDisasters());
    }

    // A Citizen or Admin can report a disaster
    @PostMapping("/report")
    public ResponseEntity<Disaster> reportDisaster(@RequestBody Disaster disaster) {
        return ResponseEntity.ok(disasterService.reportDisaster(disaster));
    }

    // Only Admin or Officer should be able to update status
    // For now, any authenticated user can, but you can restrict it later
    @PutMapping("/{id}/status")
    public ResponseEntity<Disaster> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(disasterService.updateDisasterStatus(id, status));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Disaster> getById(@PathVariable Long id) {
        return ResponseEntity.ok(disasterService.getDisasterById(id));
    }
}