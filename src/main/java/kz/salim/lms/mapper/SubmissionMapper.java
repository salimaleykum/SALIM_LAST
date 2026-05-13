package kz.salim.lms.mapper;

import kz.salim.lms.model.Submission;
import kz.salim.lms.payload.request.SubmissionRequest;
import kz.salim.lms.payload.response.SubmissionResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public final class SubmissionMapper {

    public static Submission map(ResultSet rs) throws SQLException {
        Submission model = new Submission();
        model.setId(rs.getLong("id"));
        model.setTaskId(rs.getLong("task_id"));
        model.setStudentId(rs.getLong("student_id"));
        model.setAnswerText(rs.getString("answer_text"));
        model.setFilePath(rs.getString("file_path"));
        model.setStatus(rs.getString("status"));
        model.setGrade(rs.getObject("grade") != null ? rs.getInt("grade") : null);
        model.setComment(rs.getString("comment"));
        Timestamp checkedAt = rs.getTimestamp("checked_at");
        if (checkedAt != null) {
            model.setCheckedAt(checkedAt.toLocalDateTime());
        }
        return model;
    }

    public static SubmissionResponse toResponse(Submission model) {
        SubmissionResponse payload = new SubmissionResponse();
        payload.setId(model.getId());
        payload.setTaskId(model.getTaskId());
        payload.setStudentId(model.getStudentId());
        payload.setAnswerText(model.getAnswerText());
        payload.setFilePath(model.getFilePath());
        payload.setStatus(model.getStatus());
        payload.setGrade(model.getGrade());
        payload.setComment(model.getComment());
        payload.setCheckedAt(model.getCheckedAt());
        return payload;
    }

    public static Submission fromRequest(SubmissionRequest payload) {
        Submission model = new Submission();
        model.setId(payload.getId());
        model.setTaskId(payload.getTaskId());
        model.setStudentId(payload.getStudentId());
        model.setAnswerText(payload.getAnswerText());
        model.setFilePath(payload.getFilePath());
        model.setStatus("NOT_STARTED");
        return model;
    }
}
