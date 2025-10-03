package hcmute.edu.vn.web.Entity;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users") // Có thể bỏ qua
@NoArgsConstructor
@AllArgsConstructor
public class Employee extends User{
    @NotBlank(message = "Manager ID is required")
    private String managerId;
    @NotBlank(message = "Department is required")
    private String department;
}
