package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.demo.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    
    // CORRECTION: Ajoutez @Query avec le paramètre nommé correctement
    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.university")
    List<Student> findAllWithUniversity();
    
    // CORRECTION: Utilisez un paramètre nommé
    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.university WHERE s.id = :studentId")
    Optional<Student> findByIdWithUniversity(@Param("studentId") Long id);
    
    
}