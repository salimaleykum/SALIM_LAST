package kz.salim.lms.service;

import kz.salim.lms.model.Task;
import kz.salim.lms.repository.TaskRepository;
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
public class TaskService {

    private final TaskRepository taskRepository;
    private final DataSource ds;

    public Task findById(Long id) {
        try (Connection con = ds.getConnection()) {
            return taskRepository.findById(con, id).orElse(null);
        } catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }
    }

    public List<Task> findByGroupId(Long groupId) {
        try (Connection con = ds.getConnection()) {
            return taskRepository.findByGroupId(con, groupId);
        } catch (Exception e) {
            log.error(e.getMessage());
            return new ArrayList<>();
        }
    }

    public List<Task> findByTutorId(Long tutorId) {
        try (Connection con = ds.getConnection()) {
            return taskRepository.findByTutorId(con, tutorId);
        } catch (Exception e) {
            log.error(e.getMessage());
            return new ArrayList<>();
        }
    }

    public Task save(Task model) {
        try (Connection con = ds.getConnection()) {
            if (model.getId() == null || model.getId() == 0) {
                taskRepository.insert(con, model);
            } else {
                taskRepository.update(con, model);
            }
            return model;
        } catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }
    }

    public void delete(Long id) {
        try (Connection con = ds.getConnection()) {
            taskRepository.delete(con, id);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
}
