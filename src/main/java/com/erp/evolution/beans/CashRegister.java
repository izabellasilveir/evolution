package com.erp.evolution.beans;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.erp.evolution.enums.StatusEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor 
@AllArgsConstructor 
@Getter 
@Setter 
@Table(name = "cash_register") 
public class CashRegister {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusEnum status;

    @Column(name="opening_balance", nullable=false)
    private BigDecimal openingBalance;

    @Column(name="closing_balance")
    private BigDecimal closingBalance;

    @Column(name="opened_at")
    private LocalDateTime openedAt;

    @Column(name="closed_at")
    private LocalDateTime closedAt;

    @OneToMany(mappedBy = "cashRegister")
    private List<CashMovement> movements;
}
