package com.erp.evolution.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erp.evolution.beans.Purchase;
import com.erp.evolution.enums.StatusEnum;

@Repository
public interface PurchaseRepository extends JpaRepository<Purchase, Long> {

    List<Purchase> findBySupplierId(Long supplierId);

    List<Purchase> findByUserId(String userId);

    List<Purchase> findByStatus(StatusEnum status);
}
