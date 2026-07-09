package Teste.Final.demo.CooperativeMagmentSystem.DTOS;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO {
    private Long user_id;
    private String username;
    private String email;
    private String roleName;
    private Boolean status;


}
