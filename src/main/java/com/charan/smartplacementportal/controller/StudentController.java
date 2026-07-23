package com.charan.smartplacementportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.charan.smartplacementportal.entity.Student;
import com.charan.smartplacementportal.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Add Student
    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student) {

        Student savedStudent = studentService.saveStudent(student);

        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // Get All Students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {

        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Get Student By ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {

        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // Update Student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody Student student) {

        return ResponseEntity.ok(studentService.updateStudent(id, student));
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {

        return ResponseEntity.ok(studentService.deleteStudent(id));
    }

    // Search by Department
    @GetMapping("/department/{department}")
    public ResponseEntity<List<Student>> getStudentsByDepartment(
            @PathVariable String department) {

        return ResponseEntity.ok(studentService.getStudentsByDepartment(department));
    }

    // Search by Name
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Student>> getStudentsByName(
            @PathVariable String name) {

        return ResponseEntity.ok(studentService.getStudentsByName(name));
    }

    // Search by CGPA
    @GetMapping("/cgpa/{cgpa}")
    public ResponseEntity<List<Student>> getStudentsByCgpa(
            @PathVariable double cgpa) {

        return ResponseEntity.ok(studentService.getStudentsByCgpa(cgpa));
    }

    // Apply for Placement Drive
    @PostMapping("/{studentId}/apply/{driveId}")
    public ResponseEntity<Student> applyForDrive(
            @PathVariable Long studentId,
            @PathVariable Long driveId) {

        return ResponseEntity.ok(studentService.applyForDrive(studentId, driveId));
    }
}