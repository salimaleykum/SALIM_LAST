package kz.salim.lms.repository;

import kz.salim.lms.mapper.DepartmentMapper;
import kz.salim.lms.model.Department;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class DepartmentRepository {

    public Optional<Department> findById(Connection con, Long id) throws SQLException {
        String query = "select * from departments where id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)){
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(DepartmentMapper.map(rs));
                }
                return Optional.empty();
            }
        }
    }

    public List<Department> findByFacultyId(Connection con, Long facultyId) throws SQLException {
        String query = "select * from departments where faculty_id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)){
            ps.setLong(1, facultyId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Department> departments = new ArrayList<>();
                while (rs.next()) {
                    departments.add(DepartmentMapper.map(rs));
                }
                return departments;
            }
        }
    }


    public Department insert(Connection con, Department model) throws SQLException {
        String query = "insert into departments(name,faculty_id) values (?,?)";
        try (PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, model.getName());
            ps.setLong(2, model.getFacultyId());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    model.setId(rs.getLong(1));
                    return model;
                } return null;
            }
        }
    }


    public Department update(Connection con, Department model) throws SQLException {
        String query = "update departments set name = ?, faculty_id = ? where id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)){
            ps.setString(1, model.getName());
            ps.setLong(2, model.getFacultyId());
            ps.setLong(3, model.getId());
            ps.executeUpdate();
            return model;
        }
    }

    public void delete(Connection con, Long id ) throws SQLException {
        String query = "delete from departments where id = ?";
        try (PreparedStatement ps = con.prepareStatement(query)){
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }
}
