package com.example.schema.controller;

import com.example.schema.entity.TransactionSummary;
import com.example.schema.repository.TransactionRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionRepository repo;

    public TransactionController(TransactionRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<TransactionSummary> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{tdnm}")
    public List<TransactionSummary> byTicket(
            @PathVariable String tdnm) {
        return repo.findByTdnm(tdnm);
    }
}
