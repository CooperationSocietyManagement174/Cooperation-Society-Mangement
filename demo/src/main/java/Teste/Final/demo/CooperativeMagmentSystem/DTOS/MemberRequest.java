package Teste.Final.demo.CooperativeMagmentSystem.DTOS;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemberRequest {


        @NotBlank
        private String membershipNo;

        @NotBlank
        private String firstName;

        @NotBlank
        private String lastName;

        private String gender;

        private LocalDate dateOfBirth;

        private String phone;

        private String email;

        private String address;

        private LocalDate registrationDate;

        private String status;

        private Long userId;


}
