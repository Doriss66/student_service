package com.example.demo.service;

import com.example.demo.model.University;
import com.example.demo.repository.UniversityRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UniversityService {
    private final UniversityRepository universityRepo;

    public UniversityService(UniversityRepository universityRepo) {
        this.universityRepo = universityRepo;
    }

    public List<University> getAllUniversities() {
        return universityRepo.findAll();
    }

    public University addUniversity(University university) {
        return universityRepo.save(university);
    }
}
