package kz.salim.lms.repository;

import kz.salim.lms.mapper.SubmissionMapper;
import kz.salim.lms.model.Submission;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class SubmissionRepository {

    public Optional<Submission> findById(Connection con, Long id) throws SQLException {
        String query = "select * from submissions where id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(SubmissionMapper.map(rs));
                }
                return Optional.empty();
            }
        }
    }

    public List<Submission> findByStudentId(Connection con, Long studentId) throws SQLException {
        String query = "select * from submissions where student_id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Submission> list = new ArrayList<>();
                while (rs.next()) {
                    list.add(SubmissionMapper.map(rs));
                }
                return list;
            }
        }
    }

    public List<Submission> findByTaskId(Connection con, Long taskId) throws SQLException {
        String query = "select * from submissions where task_id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, taskId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Submission> list = new ArrayList<>();
                while (rs.next()) {
                    list.add(SubmissionMapper.map(rs));
                }
                return list;
            }
        }
    }

    public void insert(Connection con, Submission model) throws SQLException {
        String query = "insert into submissions(task_id, student_id, answer_text, file_path, status) values (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, model.getTaskId());
            ps.setLong(2, model.getStudentId());
            ps.setString(3, model.getAnswerText());
            ps.setString(4, model.getFilePath());
            ps.setString(5, model.getStatus());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    model.setId(rs.getLong(1));
                }
            }
        }
    }

    public void update(Connection con, Submission model) throws SQLException {
        String query = "update submissions set answer_text = ?, file_path = ?, status = ?, grade = ?, comment = ?, checked_at = ? where id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, model.getAnswerText());
            ps.setString(2, model.getFilePath());
            ps.setString(3, model.getStatus());
            if (model.getGrade() != null) {
                ps.setInt(4, model.getGrade());
            } else {
                ps.setNull(4, Types.INTEGER);
            }
            ps.setString(5, model.getComment());
            if (model.getCheckedAt() != null) {
                ps.setTimestamp(6, Timestamp.valueOf(model.getCheckedAt()));
            } else {
                ps.setNull(6, Types.TIMESTAMP);
            }
            ps.setLong(7, model.getId());
            ps.executeUpdate();
        }
    }

    public void delete(Connection con, Long id) throws SQLException {
        String query = "delete from submissions where id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }
}
