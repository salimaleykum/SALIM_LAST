package kz.salim.lms.controller;

import jakarta.validation.Valid;
import kz.salim.lms.mapper.DepartmentMapper;
import kz.salim.lms.model.Department;
import kz.salim.lms.payload.request.DepartmentRequest;
import kz.salim.lms.payload.response.DepartmentResponse;
import kz.salim.lms.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("v1/departments")
@RequiredArgsConstructor
@RestController
public class DepartmentController {
    private final DepartmentService service;
    @GetMapping("{id}")
    public DepartmentResponse findById(@PathVariable("id") Long id ) {
        return DepartmentMapper.toResponse(service.findById(id));
    }
    @GetMapping("faculty/{facultyId}")
    public List<DepartmentResponse> findByFacultyId(@PathVariable("facultyId") Long facultyId) {
        return service.findByFacultyId(facultyId).stream().map(DepartmentMapper::toResponse).collect(Collectors.toList());
    }

    @PostMapping
    public Department save(@Valid @RequestBody DepartmentRequest payload) {
        return service.save(DepartmentMapper.fromRequest(payload)) ;
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable("id")Long id) {
       service.delete(id);
    }
}
