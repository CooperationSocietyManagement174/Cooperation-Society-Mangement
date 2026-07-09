package Teste.Final.demo.CooperativeMagmentSystem.DTOS;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDTO {
    @NotBlank(message = "Name is required")
    private Long user_id;
    @NotBlank(message = "Username is required")
    private String username;
    @Email(message = "invalid email")
    private String email;
    @NotBlank(message = "password required")
    @Size(min = 8, message = "Password  must be at least 6 characters ")
    private String password;
}
