package Teste.Final.demo.CooperativeMagmentSystem.SHAReCONTRIBUTIONs;

import Teste.Final.demo.CooperativeMagmentSystem.Members.Member;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "share_contributions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShareContribution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "share_id")
    private Long shareId;


    @ManyToOne
    @JoinColumn(name = "member_id",nullable = false)
    private Member member;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(name = "payment_method")
    private String paymentMethod;

    @Column(name = "receipt_no")
    private String receiptNo;

    @Column(name = "create_at")
    private LocalDate createdAt;
}
