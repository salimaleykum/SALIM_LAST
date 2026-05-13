package kz.salim.lms.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskRequest {
    private Long id;

    @NotNull(message = "Title can't be null!")
    @NotBlank(message = "Title is required!")
    private String title;

    private String description;

    @NotNull(message = "Deadline can't be null!")
    private LocalDateTime deadline;

    @NotNull(message = "Tutor id can't be null!")
    private Long tutorId;

    @NotNull(message = "Group id can't be null!")
    private Long groupId;
}
