package hcmute.edu.vn.web.Entity;

import jakarta.persistence.Index;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @Email(message = "Email Should be valid")
    @NotBlank(message = "Email is required")
    @Indexed(unique = true)
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    private  String refreshToken;

    @NotBlank(message = "Role is Required")
    private  String role;
    @DBRef
    private UserProfile userProfile;

    @CreatedDate
    private Date createdAt;

    @LastModifiedDate
    private Date upDate;

    private String resetPasswordToken;
    private Date resetPasswordExpire;

}
