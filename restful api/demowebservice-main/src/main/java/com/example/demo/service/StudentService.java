package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> getStudentByStudentCode(String studentCode) {
        return studentRepository.findByStudentCode(studentCode);
    }

    public Optional<Student> getStudentByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    public Student createStudent(Student student) {
        if (studentRepository.existsByStudentCode(student.getStudentCode())) {
            throw new RuntimeException("Mã sinh viên đã tồn tại: " + student.getStudentCode());
        }

        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email đã được sử dụng: " + student.getEmail());
        }

        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student studentDetails) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên với ID: " + id));

        // Kiểm tra mã sinh viên trùng lặp (nếu thay đổi)
        if (!student.getStudentCode().equals(studentDetails.getStudentCode())) {
            if (studentRepository.existsByStudentCode(studentDetails.getStudentCode())) {
                throw new RuntimeException("Mã sinh viên đã tồn tại: " + studentDetails.getStudentCode());
            }
        }

        // Kiểm tra email trùng lặp (nếu thay đổi)
        if (!student.getEmail().equals(studentDetails.getEmail())) {
            if (studentRepository.existsByEmail(studentDetails.getEmail())) {
                throw new RuntimeException("Email đã được sử dụng: " + studentDetails.getEmail());
            }
        }

        student.setStudentCode(studentDetails.getStudentCode());
        student.setFullName(studentDetails.getFullName());
        student.setEmail(studentDetails.getEmail());
        student.setPhoneNumber(studentDetails.getPhoneNumber());
        student.setDateOfBirth(studentDetails.getDateOfBirth());
        student.setAddress(studentDetails.getAddress());
        student.setMajor(studentDetails.getMajor());
        student.setGpa(studentDetails.getGpa());
        student.setEnrollmentYear(studentDetails.getEnrollmentYear());

        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên với ID: " + id));

        studentRepository.delete(student);
    }

    public List<Student> searchStudentsByName(String fullName) {
        return studentRepository.findByFullNameContainingIgnoreCase(fullName);
    }

    public List<Student> getStudentsByMajor(String major) {
        return studentRepository.findByMajorIgnoreCase(major);
    }

    public List<Student> getStudentsByGpaRange(Double minGpa, Double maxGpa) {
        return studentRepository.findByGpaBetween(minGpa, maxGpa);
    }

    public List<Student> getStudentsByEnrollmentYear(Integer year) {
        return studentRepository.findByEnrollmentYear(year);
    }

    public List<Student> getExcellentStudents(Double minGpa) {
        return studentRepository.findByGpaGreaterThanEqual(minGpa);
    }

    public List<Student> searchStudents(String fullName, String major, Double minGpa,
                                        Double maxGpa, Integer enrollmentYear) {
        return studentRepository.searchStudents(fullName, major, minGpa, maxGpa, enrollmentYear);
    }

    public List<String> getAllMajors() {
        return studentRepository.findAllMajors();
    }

    public List<Integer> getAllEnrollmentYears() {
        return studentRepository.findAllEnrollmentYears();
    }

    public long countStudentsByMajor(String major) {
        return studentRepository.countByMajorIgnoreCase(major);
    }

    public long countStudentsByEnrollmentYear(Integer year) {
        return studentRepository.countByEnrollmentYear(year);
    }

    public boolean studentExists(Long id) {
        return studentRepository.existsById(id);
    }

    public boolean studentCodeExists(String studentCode) {
        return studentRepository.existsByStudentCode(studentCode);
    }

    public boolean emailExists(String email) {
        return studentRepository.existsByEmail(email);
    }

    public Student updateGpa(Long id, Double gpa) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên với ID: " + id));

        if (gpa < 0.0 || gpa > 4.0) {
            throw new RuntimeException("GPA phải nằm trong khoảng từ 0.0 đến 4.0");
        }

        student.setGpa(gpa);
        return studentRepository.save(student);
    }
}