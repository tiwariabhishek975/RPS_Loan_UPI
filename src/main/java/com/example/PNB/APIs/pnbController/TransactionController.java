package com.example.PNB.APIs.pnbController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.PNB.APIs.dto.TransactionFilterRequest;
import com.example.PNB.APIs.dto.TransactionFilterResponse;
import com.example.PNB.APIs.pnbServices.TransactionService;
//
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

//chnage