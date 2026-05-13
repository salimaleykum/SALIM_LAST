package kz.salim.lms.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Task {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime deadline;
    private Long tutorId;
    private Long groupId;
}
