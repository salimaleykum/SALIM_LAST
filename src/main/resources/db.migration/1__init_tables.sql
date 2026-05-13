CREATE TABLE IF NOT EXISTS departments (
                                           id INT AUTO_INCREMENT PRIMARY KEY,
                                           name VARCHAR(255) NOT NULL,
                                           faculty_id INT NOT NULL
);

CREATE TABLE IF NOT EXISTS tasks (
                                     id INT AUTO_INCREMENT PRIMARY KEY,
                                     title VARCHAR(255) NOT NULL,
                                     description TEXT,
                                     deadline DATETIME NOT NULL,
                                     tutor_id INT NOT NULL,
                                     group_id INT NOT NULL
);

CREATE TABLE IF NOT EXISTS submissions (
                                           id INT AUTO_INCREMENT PRIMARY KEY,
                                           task_id INT NOT NULL,
                                           student_id BIGINT NOT NULL,
                                           answer_text TEXT,
                                           file_path VARCHAR(500),
                                           status VARCHAR(20) DEFAULT 'NOT_STARTED',
                                           grade INT,
                                           comment TEXT,
                                           checked_at DATETIME
);

CREATE TABLE IF NOT EXISTS students (
                                        id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                        name VARCHAR(255) NOT NULL,
                                        group_id BIGINT NOT NULL
);

INSERT INTO students (name, group_id) VALUES
                                          ('Студент 1', 1),
                                          ('Студент 2', 1),
                                          ('Студент 3', 2),
                                          ('Студент 4', 2);

-- ALTER TABLE submissions
--    ADD CONSTRAINT fk_submissions_task
--        FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE;

-- ALTER TABLE submissions
--    ADD CONSTRAINT fk_submissions_student
--         FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE;