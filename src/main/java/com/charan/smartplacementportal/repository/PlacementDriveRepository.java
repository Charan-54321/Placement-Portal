package com.charan.smartplacementportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.charan.smartplacementportal.entity.PlacementDrive;

public interface PlacementDriveRepository extends JpaRepository<PlacementDrive, Long> {

    // Find drives by company name
    List<PlacementDrive> findByCompanyName(String companyName);

    // Find drives with package greater than or equal to
    List<PlacementDrive> findByPackageOfferedGreaterThanEqual(double packageOffered);

    // Find drives where minimum CGPA is less than or equal to
    List<PlacementDrive> findByMinimumCgpaLessThanEqual(double minimumCgpa);

}