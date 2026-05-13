package kz.salim.lms.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Submission {
    private Long id;
    private Long taskId;
    private Long studentId;
    private String answerText;
    private String filePath;
    private String status;
    private Integer grade;
    private String comment;
    private LocalDateTime checkedAt;
}
