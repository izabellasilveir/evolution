package com.erp.evolution.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erp.evolution.beans.Supplier;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    Optional<Supplier> findByCpfCnpj(String cpfCnpj);

    Optional<Supplier> findByEmail(String email);

    List<Supplier> findByActive(Boolean active);

    boolean existsByCpfCnpj(String cpfCnpj);

    boolean existsByEmail(String email);
}
