package kz.salim.lms.mapper;

import kz.salim.lms.model.Department;
import kz.salim.lms.payload.request.DepartmentRequest;
import kz.salim.lms.payload.response.DepartmentResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public final class DepartmentMapper {

    public static Department map(ResultSet rs) throws SQLException{
        Department model = new Department();
        model.setId(rs.getLong("id"));
        model.setName(rs.getString("name"));
        model.setFacultyId(rs.getLong("faculty_id"));
        return model;
    }

    public static DepartmentResponse toResponse(Department model) {
        DepartmentResponse payload = new DepartmentResponse();
        payload.setId(model.getId());
        payload.setName(model.getName());
        payload.setFacultyId(model.getFacultyId());
        return payload;
    }

    public static Department fromRequest(DepartmentRequest payload) {
        Department model = new Department();
        model.setId(payload.getId());
        model.setName(payload.getName());
        model.setFacultyId(payload.getFacultyId());
        return model;
    }

}
