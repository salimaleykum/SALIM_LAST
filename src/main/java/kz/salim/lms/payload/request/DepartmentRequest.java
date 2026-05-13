package kz.salim.lms.payload.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DepartmentRequest {
    private Long id;
    @NotNull(message = "Name can't be null!")
    @NotBlank(message = "Name is required!")
    private String name;
    @Min(value = 1, message = "Min is 1")
    @Max(value = 100, message = "Max is 100")
    private Long facultyId;
}
