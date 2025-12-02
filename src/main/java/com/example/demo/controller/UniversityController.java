package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.University;
import com.example.demo.service.UniversityService;

import java.util.List;

@RestController
@RequestMapping("/api/universities")

public class UniversityController {

    private final UniversityService universityService;

    public UniversityController(UniversityService universityService) {
        this.universityService = universityService;
    }

    @GetMapping
    public List<University> getAllUniversities() {
        return universityService.getAllUniversities();
    }

    @PostMapping
    public University addUniversity(@RequestBody University university) {
        return universityService.addUniversity(university);
    }
}
