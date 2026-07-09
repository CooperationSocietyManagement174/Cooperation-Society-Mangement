package Teste.Final.demo.CooperativeMagmentSystem.ShareAccounts;

import Teste.Final.demo.CooperativeMagmentSystem.Members.Member;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "share_accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShareAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_id")
    private Long accountId;

    @OneToOne
    @JoinColumn( name = "member_id", nullable = false)
    private Member member;


    @Column(name = "total_share", nullable = false)
    private BigDecimal totalShare;

    @Column(name = "last_update")
    private LocalDateTime lastUpdate;


}
