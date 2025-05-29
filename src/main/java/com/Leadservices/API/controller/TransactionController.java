package com.Leadservices.API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Leadservices.API.dto.TransactionFilterRequest;
import com.Leadservices.API.dto.TransactionFilterResponse;
import com.Leadservices.API.services.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/filter")
    public ResponseEntity<Page<TransactionFilterResponse>> getFilteredTransactions(
            @RequestBody TransactionFilterRequest filterRequest) {

        Page<TransactionFilterResponse> transactions = transactionService.getFilteredTransactions(
                filterRequest.getFromDate(),
                filterRequest.getToDate(),
                filterRequest.getKamId(),
                filterRequest.getPage(),
                filterRequest.getSize());

        return ResponseEntity.ok(transactions);
    }
}
