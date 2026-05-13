package kz.salim.lms.controller;

import kz.salim.lms.model.Student;
import kz.salim.lms.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequestMapping("v1/students")
@RequiredArgsConstructor
@RestController
public class StudentController {

    private final StudentService service;

    @GetMapping("{id}")
    public Student findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }
}