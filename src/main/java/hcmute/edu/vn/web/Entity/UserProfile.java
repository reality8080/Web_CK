package hcmute.edu.vn.web.Entity;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;

import java.util.Date;

public class UserProfile {
    @Id
    private String id;

    @NotBlank(message = "Full name is required")
    private String fullName;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    private String address;

    private Date dateOfBirth;
}
