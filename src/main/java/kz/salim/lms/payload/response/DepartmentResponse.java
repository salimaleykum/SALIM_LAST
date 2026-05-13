package kz.salim.lms.payload.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Data
public class DepartmentResponse {
    private Long id;
    private String name;
    @JsonIgnore
    private Long facultyId;
}
