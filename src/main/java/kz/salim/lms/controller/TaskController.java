package kz.salim.lms.controller;

import jakarta.validation.Valid;
import kz.salim.lms.mapper.TaskMapper;
import kz.salim.lms.model.Task;
import kz.salim.lms.payload.request.TaskRequest;
import kz.salim.lms.payload.response.TaskResponse;
import kz.salim.lms.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("v1/tasks")
@RequiredArgsConstructor
@RestController
public class TaskController {

    private final TaskService service;

    @GetMapping("{id}")
    public TaskResponse findById(@PathVariable("id") Long id) {
        return TaskMapper.toResponse(service.findById(id));
    }

    @GetMapping("group/{groupId}")
    public List<TaskResponse> findByGroupId(@PathVariable("groupId") Long groupId) {
        return service.findByGroupId(groupId).stream()
                .map(TaskMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("tutor/{tutorId}")
    public List<TaskResponse> findByTutorId(@PathVariable("tutorId") Long tutorId) {
        return service.findByTutorId(tutorId).stream()
                .map(TaskMapper::toResponse)
                .collect(Collectors.toList());
    }

    @PostMapping
    public Task save(@Valid @RequestBody TaskRequest payload) {
        return service.save(TaskMapper.fromRequest(payload));
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable("id") Long id) {
        service.delete(id);
    }
}
