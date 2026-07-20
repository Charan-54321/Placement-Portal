package com.charan.smartplacementportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.charan.smartplacementportal.entity.Student;
import com.charan.smartplacementportal.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Add Student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Update Student
    public Student updateStudent(Long id, Student updatedStudent) {
        Student student = studentRepository.findById(id).orElse(null);

        if (student != null) {
            student.setName(updatedStudent.getName());
            student.setEmail(updatedStudent.getEmail());
            student.setDepartment(updatedStudent.getDepartment());
            student.setCgpa(updatedStudent.getCgpa());

            return studentRepository.save(student);
        }

        return null;
    }

    // Delete Student
    public String deleteStudent(Long id) {
        studentRepository.deleteById(id);
        return "Student deleted successfully!";
    }

    // Find Students by Department
    public List<Student> getStudentsByDepartment(String department) {
        return studentRepository.findByDepartment(department);
    }

    // Find Students by Name
    public List<Student> getStudentsByName(String name) {
        return studentRepository.findByName(name);
    }

    // Find Students by CGPA Greater Than
    public List<Student> getStudentsByCgpa(double cgpa) {
        return studentRepository.findByCgpaGreaterThan(cgpa);
    }
}