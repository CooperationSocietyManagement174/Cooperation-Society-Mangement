package Teste.Final.demo.CooperativeMagmentSystem.LoanApplication;


import Teste.Final.demo.CooperativeMagmentSystem.LoanRepayment.LoanRepayment;
import Teste.Final.demo.CooperativeMagmentSystem.Members.Member;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "loan_applications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "loan_id")
    private  Long loanId;

    @ManyToOne
    @JoinColumn(name = "member_id",nullable = false)
    private Member member;



    @Column(name = "application_date")
    private LocalDate applicationDate;

    @Column(name = "amount_requested",nullable = false)
    private BigDecimal amountRequested;

    @Column(name = "interest_rate")
    private BigDecimal interestRate;


   @Column(name = "duration_months")
    private Integer durationMonths;

    @Column(columnDefinition = "TEXT")
    private String purpose;

    private String status;

    @Column(name = "approved_amount")
    private BigDecimal approvedAmount;

    @Column(name = "approved_date")
    private LocalDate approvedDate;
    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL)
    private List<LoanRepayment> repayments = new ArrayList<>();
}
