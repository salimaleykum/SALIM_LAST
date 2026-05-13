package kz.salim.lms.payload.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubmissionRequest {
    private Long id;

    @NotNull(message = "Task id can't be null!")
    private Long taskId;

    @NotNull(message = "Student id can't be null!")
    private Long studentId;

    private String answerText;
    private String filePath;
}
