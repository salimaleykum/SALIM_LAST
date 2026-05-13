package kz.salim.lms.model;

import lombok.Data;

@Data
public class Tutor {
    private Long id;
    private String lastname;
    private String firstname;
    private String patronymic;
    private String departmentId;
}
