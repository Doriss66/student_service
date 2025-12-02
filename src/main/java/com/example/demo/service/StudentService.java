// StudentService.java
package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.model.University;
import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.UniversityRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepo;
    private final UniversityRepository universityRepo; // Ajoutez ceci

    public StudentService(StudentRepository studentRepo, UniversityRepository universityRepo) {
        this.studentRepo = studentRepo;
        this.universityRepo = universityRepo; // Ajoutez ceci
    }

    // MODIFIEZ CETTE MÉTHODE
    public List<Student> getAllStudents() {
        // Utilisez la méthode avec jointure au lieu de findAll()
        return studentRepo.findAllWithUniversity();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepo.findByIdWithUniversity(id);
    }

    // MODIFIEZ LA MÉTHODE addStudent POUR GÉRER L'UNIVERSITÉ CORRECTEMENT
    public Student addStudent(Student student) {
        // Si l'étudiant a une université avec seulement l'ID
        if (student.getUniversity() != null && student.getUniversity().getId() != null) {
            // Chargez l'université complète depuis la base
            University university = universityRepo.findById(student.getUniversity().getId())
                .orElseThrow(() -> new RuntimeException("Université non trouvée avec l'ID: " + student.getUniversity().getId()));
            student.setUniversity(university);
        }
        return studentRepo.save(student);
    }

    public Student updateStudent(Long id, Student newStudent) {
        return studentRepo.findById(id)
                .map(s -> {
                    s.setFirstName(newStudent.getFirstName());
                    s.setLastName(newStudent.getLastName());
                    s.setEmail(newStudent.getEmail());
                    
                    // Gestion de l'université
                    if (newStudent.getUniversity() != null && newStudent.getUniversity().getId() != null) {
                        University university = universityRepo.findById(newStudent.getUniversity().getId())
                            .orElseThrow(() -> new RuntimeException("Université non trouvée"));
                        s.setUniversity(university);
                    } else {
                        s.setUniversity(null);
                    }
                    
                    return studentRepo.save(s);
                }).orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));
    }

    public void deleteStudent(Long id) {
        studentRepo.deleteById(id);
    }
}