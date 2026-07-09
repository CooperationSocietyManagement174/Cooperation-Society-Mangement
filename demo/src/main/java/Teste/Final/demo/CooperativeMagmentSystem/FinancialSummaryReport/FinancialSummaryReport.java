package Teste.Final.demo.CooperativeMagmentSystem.FinancialSummaryReport;

import Teste.Final.demo.CooperativeMagmentSystem.User.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "financial_summary_reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialSummaryReport {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "report_id")
    private Long reportId;


    @Column(name = "report_period")
    private String reportPeriod;

    @Column(name = "total_income")
    private BigDecimal totalIncome;

    @Column(name = "total_expense")
    private BigDecimal totalExpense;

    @Column(nullable = false)
    private BigDecimal netProfit;

    @Column(name = "total_shares")
    private BigDecimal totalShares;

    @Column(name = "total_loans")
    private BigDecimal totalLoans;

    @Column(name = "total_repayments")
    private BigDecimal totalRepayments;

    @Column(name = "total_dividends")
    private BigDecimal totalDividends;

    @ManyToOne
    @JoinColumn(name = "generated_by")
    private User generatedBy;

    @Column(name = "generated_at")
    private LocalDateTime generatedAt;


}
