package Teste.Final.demo.CooperativeMagmentSystem.DTOS;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MemberResponse {




        private Long memberId;

        private String membershipNo;

        private String firstName;

        private String lastName;

        private String phone;

        private String email;

        private String status;


}
