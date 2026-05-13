package kz.salim.lms.service;

import kz.salim.lms.model.Student;
import kz.salim.lms.property.DBProperty;
import kz.salim.lms.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repository;
    private final DBProperty dbProperty;

    public Student findById(Long id) {
        try (Connection con = DriverManager.getConnection(
                dbProperty.getUrl(), dbProperty.getUsername(), dbProperty.getPassword())) {
            return repository.findById(con, id)
                    .orElseThrow(() -> new RuntimeException("Student not found"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}