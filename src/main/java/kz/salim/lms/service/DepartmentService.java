package kz.salim.lms.service;

import kz.salim.lms.enums.Status;
import kz.salim.lms.mapper.DepartmentMapper;
import kz.salim.lms.model.Department;
import kz.salim.lms.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DataSource ds;

    public Department findById(Long id) {
        try (Connection con = ds.getConnection()) {
            return departmentRepository.findById(con, id).orElse(null);
        } catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }
    }

    public List<Department> findByFacultyId(Long facultyId)   {
        try (Connection con = ds.getConnection() ) {
            return departmentRepository.findByFacultyId(con, facultyId);
        } catch (Exception e ) {
            log.error(e.getMessage());
            return new ArrayList<>();
        }
    }

    public Department save(Department model) {
        if (model == null) return null;
        try (Connection con = ds.getConnection()) {
            if (model.getId() == null || model.getId() == 0 ) {
                return departmentRepository.insert(con, model);
            }
            return departmentRepository.update(con, model);
        } catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }
    }

    public void delete(Long id) {
        try (Connection con = ds.getConnection()) {
            departmentRepository.delete(con,id);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }




}
