package com.charan.smartplacementportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.charan.smartplacementportal.entity.PlacementDrive;
import com.charan.smartplacementportal.repository.PlacementDriveRepository;

@Service
public class PlacementDriveService {

    @Autowired
    private PlacementDriveRepository placementDriveRepository;

    // Add Placement Drive
    public PlacementDrive savePlacementDrive(PlacementDrive drive) {
        return placementDriveRepository.save(drive);
    }

    // Get All Placement Drives
    public List<PlacementDrive> getAllPlacementDrives() {
        return placementDriveRepository.findAll();
    }

    // Update Placement Drive
    public PlacementDrive updatePlacementDrive(Long id, PlacementDrive updatedDrive) {

        PlacementDrive drive = placementDriveRepository.findById(id).orElse(null);

        if (drive != null) {
            drive.setCompanyName(updatedDrive.getCompanyName());
            drive.setJobRole(updatedDrive.getJobRole());
            drive.setPackageOffered(updatedDrive.getPackageOffered());
            drive.setMinimumCgpa(updatedDrive.getMinimumCgpa());
            drive.setDriveDate(updatedDrive.getDriveDate());

            return placementDriveRepository.save(drive);
        }

        return null;
    }

    // Delete Placement Drive
    public String deletePlacementDrive(Long id) {
        placementDriveRepository.deleteById(id);
        return "Placement Drive deleted successfully!";
    }

    // Search by Company Name
    public List<PlacementDrive> getDrivesByCompany(String companyName) {
        return placementDriveRepository.findByCompanyName(companyName);
    }

    // Search by Package
    public List<PlacementDrive> getDrivesByPackage(double packageOffered) {
        return placementDriveRepository.findByPackageOfferedGreaterThanEqual(packageOffered);
    }

    // Search by Minimum CGPA
    public List<PlacementDrive> getDrivesByCgpa(double minimumCgpa) {
        return placementDriveRepository.findByMinimumCgpaLessThanEqual(minimumCgpa);
    }
}