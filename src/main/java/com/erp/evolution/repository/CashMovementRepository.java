package com.erp.evolution.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erp.evolution.beans.CashMovement;

@Repository
public interface CashMovementRepository extends JpaRepository<CashMovement, String> {

    List<CashMovement> findByCashRegisterId(Long cashRegisterId);

    List<CashMovement> findByUserId(String userId);
}
