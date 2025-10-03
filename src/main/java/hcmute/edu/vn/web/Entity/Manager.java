package hcmute.edu.vn.web.Entity;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.util.List;

public class Manager extends User{
    @NotBlank(message = "Department is required")
    private String department;
    @DBRef
    private List<String> employeeIds;
}
