package Teste.Final.demo.CooperativeMagmentSystem.Members;

import Teste.Final.demo.CooperativeMagmentSystem.User.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "members")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "member_id")
    private Long memberId;

    @Column(name = "membershipNo" , nullable = false, unique = true)
    private String membershipNo;


    @Column( name = "first_name", nullable = false)
    private String firstname;

    @Column( name = "last_name", nullable = false)
    private String lastname;


    private String gender;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    private String phone;

    private String email;

    @Column(columnDefinition = "TEXT")
    private String address;

    @Column(name = "registration_date")
    private LocalDate registrationDate;

    private String status;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
