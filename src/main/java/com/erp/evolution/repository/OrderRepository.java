package com.erp.evolution.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erp.evolution.beans.Order;
import com.erp.evolution.enums.StatusEnum;

@Repository
public interface OrderRepository extends JpaRepository<Order, String> {

    List<Order> findByCustomerId(Long customerId);

    List<Order> findByStatus(StatusEnum status);
}
