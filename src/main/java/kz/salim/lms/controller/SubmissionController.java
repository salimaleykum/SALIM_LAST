package kz.salim.lms.controller;

import jakarta.validation.Valid;
import kz.salim.lms.mapper.SubmissionMapper;
import kz.salim.lms.model.Submission;
import kz.salim.lms.payload.request.SubmissionRequest;
import kz.salim.lms.payload.response.SubmissionResponse;
import kz.salim.lms.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

@RequestMapping("v1/submissions")
@RequiredArgsConstructor
@RestController
public class SubmissionController {

    private final SubmissionService service;

    @GetMapping("{id}")
    public SubmissionResponse findById(@PathVariable("id") Long id) {
        return SubmissionMapper.toResponse(service.findById(id));
    }
    @GetMapping("files/{fileName}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String fileName) throws IOException {
        Path filePath = Paths.get("uploads/").resolve(fileName);
        Resource resource = new UrlResource(filePath.toUri());
        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .body(resource);
    }

    // Студент видит свои решения
    @GetMapping("student/{studentId}")
    public List<SubmissionResponse> findByStudentId(@PathVariable("studentId") Long studentId) {
        return service.findByStudentId(studentId).stream()
                .map(SubmissionMapper::toResponse)
                .collect(Collectors.toList());
    }

    // Преподаватель видит все решения по заданию
    @GetMapping("task/{taskId}")
    public List<SubmissionResponse> findByTaskId(@PathVariable("taskId") Long taskId) {
        return service.findByTaskId(taskId).stream()
                .map(SubmissionMapper::toResponse)
                .collect(Collectors.toList());
    }

    // Студент отправляет решение
    @PostMapping
    public Submission save(@Valid @RequestBody SubmissionRequest payload) {
        return service.save(SubmissionMapper.fromRequest(payload));
    }

    // Преподаватель проверяет решение: PUT /v1/submissions/5/review?grade=90&comment=Хорошо
    @PutMapping("{id}/review")
    public SubmissionResponse review(
            @PathVariable("id") Long id,
            @RequestParam("grade") Integer grade,
            @RequestParam("comment") String comment) {
        return SubmissionMapper.toResponse(service.review(id, grade, comment));
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable("id") Long id) {
        service.delete(id);
    }

    @PostMapping("upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        // Проверка типа файла
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase();
        List<String> allowed = List.of("pdf", "doc", "docx", "zip", "jpg", "png");
        if (!allowed.contains(extension)) {
            return ResponseEntity.badRequest().body("Недопустимый тип файла");
        }

        // Проверка размера (20MB)
        if (file.getSize() > 20 * 1024 * 1024) {
            return ResponseEntity.badRequest().body("Файл слишком большой");
        }

        // Сохранение файла
        String uploadDir = "uploads/";
        Files.createDirectories(Paths.get(uploadDir));
        String fileName = UUID.randomUUID() + "_" + originalFilename;
        Path filePath = Paths.get(uploadDir + fileName);
        Files.write(filePath, file.getBytes());

        return ResponseEntity.ok(fileName);
    }

}
