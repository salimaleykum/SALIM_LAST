package kz.salim.lms.service;

import kz.salim.lms.model.Submission;
import kz.salim.lms.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final DataSource ds;

    public Submission findById(Long id) {
        try (Connection con = ds.getConnection()) {
            return submissionRepository.findById(con, id).orElse(null);
        } catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }
    }

    public List<Submission> findByStudentId(Long studentId) {
        try (Connection con = ds.getConnection()) {
            return submissionRepository.findByStudentId(con, studentId);
        } catch (Exception e) {
            log.error(e.getMessage());
            return new ArrayList<>();
        }
    }

    public List<Submission> findByTaskId(Long taskId) {
        try (Connection con = ds.getConnection()) {
            return submissionRepository.findByTaskId(con, taskId);
        } catch (Exception e) {
            log.error(e.getMessage());
            return new ArrayList<>();
        }
    }

    public Submission save(Submission model) {
        try (Connection con = ds.getConnection()) {
            if (model.getId() == null || model.getId() == 0) {
                submissionRepository.insert(con, model);
            } else {
                submissionRepository.update(con, model);
            }
            return model;
        } catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }
    }

    // Преподаватель проверяет решение: выставляет оценку и комментарий
    public Submission review(Long id, Integer grade, String comment) {
        try (Connection con = ds.getConnection()) {
            Submission model = submissionRepository.findById(con, id).orElse(null);
            if (model == null) return null;
            model.setGrade(grade);
            model.setComment(comment);
            model.setStatus("CHECKED");
            model.setCheckedAt(LocalDateTime.now());
            submissionRepository.update(con, model);
            return model;
        } catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }
    }

    public void delete(Long id) {
        try (Connection con = ds.getConnection()) {
            submissionRepository.delete(con, id);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
}
