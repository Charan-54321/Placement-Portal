package com.charan.smartplacementportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.charan.smartplacementportal.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByDepartment(String department);

    List<Student> findByName(String name);

    List<Student> findByCgpaGreaterThan(double cgpa);

}