package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.dto.TransactionFilterResponse;
import com.example.PNB.APIs.PNBEntity.Transaction;
import com.example.PNB.APIs.PNBRepository.TransactionRepository;

import java.util.Date;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public Page<TransactionFilterResponse> getFilteredTransactions(Date fromDate, Date toDate, String kamId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Transaction> transactions = transactionRepository.findFilteredTransactions(fromDate, toDate, kamId, pageable);
        return transactions.map(transaction -> new TransactionFilterResponse(
                transaction.getTransactionId(),
                transaction.getUserMasterEntity().getUserid(),
                transaction.getUserMasterEntity().getUserName(),
                transaction.getUserMasterEntity().getUserType(),
                transaction.getTranAmount(),
                transaction.getTranStatus(),
                transaction.getTranType(),
                transaction.getTransactionOn(),
                transaction.getBcAgentId()
        ));
    }
}
