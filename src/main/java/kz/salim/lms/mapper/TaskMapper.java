package kz.salim.lms.mapper;

import kz.salim.lms.model.Task;
import kz.salim.lms.payload.request.TaskRequest;
import kz.salim.lms.payload.response.TaskResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public final class TaskMapper {

    public static Task map(ResultSet rs) throws SQLException {
        Task model = new Task();
        model.setId(rs.getLong("id"));
        model.setTitle(rs.getString("title"));
        model.setDescription(rs.getString("description"));
        Timestamp deadline = rs.getTimestamp("deadline");
        if (deadline != null) {
            model.setDeadline(deadline.toLocalDateTime());
        }
        model.setTutorId(rs.getLong("tutor_id"));
        model.setGroupId(rs.getLong("group_id"));
        return model;
    }

    public static TaskResponse toResponse(Task model) {
        TaskResponse payload = new TaskResponse();
        payload.setId(model.getId());
        payload.setTitle(model.getTitle());
        payload.setDescription(model.getDescription());
        payload.setDeadline(model.getDeadline());
        payload.setTutorId(model.getTutorId());
        payload.setGroupId(model.getGroupId());
        return payload;
    }

    public static Task fromRequest(TaskRequest payload) {
        Task model = new Task();
        model.setId(payload.getId());
        model.setTitle(payload.getTitle());
        model.setDescription(payload.getDescription());
        model.setDeadline(payload.getDeadline());
        model.setTutorId(payload.getTutorId());
        model.setGroupId(payload.getGroupId());
        return model;
    }
}
