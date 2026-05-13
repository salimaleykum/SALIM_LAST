package kz.salim.lms.repository;

import kz.salim.lms.model.Student;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.Optional;

@Repository
public class StudentRepository {

    public Optional<Student> findById(Connection con, Long id) throws SQLException {
        String query = "SELECT * FROM students WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student student = new Student();
                    student.setId(rs.getLong("id"));
                    student.setName(rs.getString("name"));
                    student.setGroupId(rs.getLong("group_id"));
                    return Optional.of(student);
                }
                return Optional.empty();
            }
        }
    }
}