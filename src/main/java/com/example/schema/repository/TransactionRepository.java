package com.example.schema.repository;

import com.example.schema.entity.TransactionSummary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository
        extends JpaRepository<TransactionSummary, Long> {

    List<TransactionSummary> findByTdnm(String tdnm);
}
