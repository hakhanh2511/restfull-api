package com.example.demo.repository;

import com.example.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentCode(String studentCode);

    Optional<Student> findByEmail(String email);

    List<Student> findByFullNameContainingIgnoreCase(String fullName);

    List<Student> findByMajorIgnoreCase(String major);

    List<Student> findByGpaBetween(Double minGpa, Double maxGpa);

    List<Student> findByEnrollmentYear(Integer enrollmentYear);

    List<Student> findByGpaGreaterThanEqual(Double gpa);

    @Query("SELECT s FROM Student s WHERE " +
            "(:fullName IS NULL OR LOWER(s.fullName) LIKE LOWER(CONCAT('%', :fullName, '%'))) AND " +
            "(:major IS NULL OR LOWER(s.major) LIKE LOWER(CONCAT('%', :major, '%'))) AND " +
            "(:minGpa IS NULL OR s.gpa >= :minGpa) AND " +
            "(:maxGpa IS NULL OR s.gpa <= :maxGpa) AND " +
            "(:enrollmentYear IS NULL OR s.enrollmentYear = :enrollmentYear)")
    List<Student> searchStudents(@Param("fullName") String fullName,
                                 @Param("major") String major,
                                 @Param("minGpa") Double minGpa,
                                 @Param("maxGpa") Double maxGpa,
                                 @Param("enrollmentYear") Integer enrollmentYear);

    @Query("SELECT DISTINCT s.major FROM Student s WHERE s.major IS NOT NULL ORDER BY s.major")
    List<String> findAllMajors();

    @Query("SELECT DISTINCT s.enrollmentYear FROM Student s WHERE s.enrollmentYear IS NOT NULL ORDER BY s.enrollmentYear DESC")
    List<Integer> findAllEnrollmentYears();

    long countByMajorIgnoreCase(String major);

    long countByEnrollmentYear(Integer enrollmentYear);

    boolean existsByStudentCode(String studentCode);

    boolean existsByEmail(String email);
}