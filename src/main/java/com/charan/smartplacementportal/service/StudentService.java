package com.charan.smartplacementportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.charan.smartplacementportal.entity.PlacementDrive;
import com.charan.smartplacementportal.entity.Student;
import com.charan.smartplacementportal.exception.PlacementDriveNotFoundException;
import com.charan.smartplacementportal.exception.StudentNotFoundException;
import com.charan.smartplacementportal.repository.PlacementDriveRepository;
import com.charan.smartplacementportal.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PlacementDriveRepository placementDriveRepository;

    // Add Student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get Student By ID
    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student with ID " + id + " not found"));
    }

    // Update Student
    public Student updateStudent(Long id, Student updatedStudent) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student with ID " + id + " not found"));

        student.setName(updatedStudent.getName());
        student.setEmail(updatedStudent.getEmail());
        student.setDepartment(updatedStudent.getDepartment());
        student.setCgpa(updatedStudent.getCgpa());

        return studentRepository.save(student);
    }

    // Delete Student
    public String deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student with ID " + id + " not found"));

        studentRepository.delete(student);

        return "Student deleted successfully!";
    }

    // Search by Department
    public List<Student> getStudentsByDepartment(String department) {
        return studentRepository.findByDepartment(department);
    }

    // Search by Name
    public List<Student> getStudentsByName(String name) {
        return studentRepository.findByName(name);
    }

    // Search by CGPA
    public List<Student> getStudentsByCgpa(double cgpa) {
        return studentRepository.findByCgpaGreaterThan(cgpa);
    }

    // Apply for Placement Drive
    public Student applyForDrive(Long studentId, Long driveId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student with ID " + studentId + " not found"));

        PlacementDrive drive = placementDriveRepository.findById(driveId)
                .orElseThrow(() ->
                        new PlacementDriveNotFoundException("Placement Drive with ID " + driveId + " not found"));

        if (!student.getPlacementDrives().contains(drive)) {
            student.getPlacementDrives().add(drive);
        }

        return studentRepository.save(student);
    }
}