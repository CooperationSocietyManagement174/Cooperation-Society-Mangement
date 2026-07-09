package Teste.Final.demo.CooperativeMagmentSystem.Dividends;

import Teste.Final.demo.CooperativeMagmentSystem.Members.Member;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "dividends")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dividend {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dividend_id")
    private  Long dividendId;

    @ManyToOne
    @JoinColumn(name = "member_id",nullable = false)
    private Member member;

    @Column(name = "financial_year")
    private String financialYear;

    @Column(name = "total_share")
    private BigDecimal totalShare;

    @Column(name = "dividend_rate")
    private BigDecimal dividendRate;

    @Column(name = "dividend_amount")
    private BigDecimal dividendAmount;

    @Column(name = "payment_date")
    private LocalDate paymentDate;

    private String status;

    @Column(name = "created_at")
    private LocalDateTime createAt;



}
