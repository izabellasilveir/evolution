package com.erp.evolution.beans;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.erp.evolution.enums.CashMovementTypeEnum;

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
@Table(name = "cash_movement") 
public class CashMovement {

    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cash_register_id", nullable = false)
    private CashRegister cashRegister;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name="type", nullable = false)
    @Enumerated(EnumType.STRING)
    private CashMovementTypeEnum type;

    @Column(name="amount", nullable = false)
    private BigDecimal amount;

    @Column(name="description")
    private String description;

    @Column(name="created_at", nullable = false)
    private LocalDateTime createdAt;
    
}
