package com.charan.smartplacementportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.charan.smartplacementportal.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}