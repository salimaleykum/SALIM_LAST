package kz.salim.lms.repository;

import kz.salim.lms.mapper.TaskMapper;
import kz.salim.lms.model.Task;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class TaskRepository {

    public Optional<Task> findById(Connection con, Long id) throws SQLException {
        String query = "select * from tasks where id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(TaskMapper.map(rs));
                }
                return Optional.empty();
            }
        }
    }

    public List<Task> findByGroupId(Connection con, Long groupId) throws SQLException {
        String query = "select * from tasks where group_id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, groupId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Task> tasks = new ArrayList<>();
                while (rs.next()) {
                    tasks.add(TaskMapper.map(rs));
                }
                return tasks;
            }
        }
    }

    public List<Task> findByTutorId(Connection con, Long tutorId) throws SQLException {
        String query = "select * from tasks where tutor_id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, tutorId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Task> tasks = new ArrayList<>();
                while (rs.next()) {
                    tasks.add(TaskMapper.map(rs));
                }
                return tasks;
            }
        }
    }

    public void insert(Connection con, Task model) throws SQLException {
        String query = "insert into tasks(title, description, deadline, tutor_id, group_id) values (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, model.getTitle());
            ps.setString(2, model.getDescription());
            ps.setTimestamp(3, Timestamp.valueOf(model.getDeadline()));
            ps.setLong(4, model.getTutorId());
            ps.setLong(5, model.getGroupId());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    model.setId(rs.getLong(1));
                }
            }
        }
    }

    public void update(Connection con, Task model) throws SQLException {
        String query = "update tasks set title = ?, description = ?, deadline = ?, tutor_id = ?, group_id = ? where id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, model.getTitle());
            ps.setString(2, model.getDescription());
            ps.setTimestamp(3, Timestamp.valueOf(model.getDeadline()));
            ps.setLong(4, model.getTutorId());
            ps.setLong(5, model.getGroupId());
            ps.setLong(6, model.getId());
            ps.executeUpdate();
        }
    }

    public void delete(Connection con, Long id) throws SQLException {
        String query = "delete from tasks where id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }
}
