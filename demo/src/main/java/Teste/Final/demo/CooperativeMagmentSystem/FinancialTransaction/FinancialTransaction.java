package Teste.Final.demo.CooperativeMagmentSystem.FinancialTransaction;

import Teste.Final.demo.CooperativeMagmentSystem.User.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "financial_transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialTransaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Long transactionId;

    @Column(name = "transaction_date")
    private LocalDate transactionDate;

    private String type;

    private String category;

    @Column(columnDefinition = "TEXT")
    private String description;

    private BigDecimal amount;


    @Column(name = "payment_method")
    private String paymentMethod;

    @Column(name = "reference_no")
    private String referenceNo;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
}
