package com.charan.smartplacementportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.charan.smartplacementportal.entity.PlacementDrive;
import com.charan.smartplacementportal.service.PlacementDriveService;

@RestController
@RequestMapping("/placement-drives")
public class PlacementDriveController {

    @Autowired
    private PlacementDriveService placementDriveService;

    // Add Placement Drive
    @PostMapping
    public PlacementDrive addPlacementDrive(@RequestBody PlacementDrive drive) {
        return placementDriveService.savePlacementDrive(drive);
    }

    // Get All Placement Drives
    @GetMapping
    public List<PlacementDrive> getAllPlacementDrives() {
        return placementDriveService.getAllPlacementDrives();
    }

    // Update Placement Drive
    @PutMapping("/{id}")
    public PlacementDrive updatePlacementDrive(@PathVariable Long id,
                                               @RequestBody PlacementDrive drive) {
        return placementDriveService.updatePlacementDrive(id, drive);
    }

    // Delete Placement Drive
    @DeleteMapping("/{id}")
    public String deletePlacementDrive(@PathVariable Long id) {
        return placementDriveService.deletePlacementDrive(id);
    }

    // Search by Company Name
    @GetMapping("/company/{companyName}")
    public List<PlacementDrive> getByCompany(@PathVariable String companyName) {
        return placementDriveService.getDrivesByCompany(companyName);
    }

    // Search by Package
    @GetMapping("/package/{packageOffered}")
    public List<PlacementDrive> getByPackage(@PathVariable double packageOffered) {
        return placementDriveService.getDrivesByPackage(packageOffered);
    }

    // Search by Minimum CGPA
    @GetMapping("/cgpa/{minimumCgpa}")
    public List<PlacementDrive> getByCgpa(@PathVariable double minimumCgpa) {
        return placementDriveService.getDrivesByCgpa(minimumCgpa);
    }
}