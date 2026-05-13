package kz.salim.lms.model;

import lombok.Data;

@Data
public class Department {
    private Long id;
    private String name;
    private Long facultyId;

}
