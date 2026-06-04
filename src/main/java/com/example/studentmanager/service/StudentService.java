package com.example.studentmanager.service;

import com.example.studentmanager.exception.StudentNotFoundException;
import com.example.studentmanager.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public StudentService() {
        // Mock dữ liệu ban đầu
        students.add(new Student(idGenerator.getAndIncrement(), "SV001", "Nguyễn Văn Toàn", "CNTT", 3.6));
        students.add(new Student(idGenerator.getAndIncrement(), "SV002", "Lê Thị Thảo", "Kinh tế", 3.2));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException("Không tìm thấy sinh viên có ID: " + id));
    }

    public Student createStudent(Student student) {
        student.setId(idGenerator.getAndIncrement());
        students.add(student);
        return student;
    }

    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = getStudentById(id);
        existing.setStudentCode(updatedStudent.getStudentCode());
        existing.setFullName(updatedStudent.getFullName());
        existing.setMajor(updatedStudent.getMajor());
        existing.setGpa(updatedStudent.getGpa());
        return existing;
    }

    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        students.remove(student);
    }
}

