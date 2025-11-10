package com.example.postgresqlproject.Service;

import com.example.postgresqlproject.Entity.Transaction;
import com.example.postgresqlproject.Repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {


    @Autowired
    private TransactionRepository repository;

    public List<Transaction>getAllTrans() {
        return repository.findAll();
    }

    public String addTransaction(Transaction newTransaction){
        repository.save(newTransaction);
        return "✅ Transaction  added successfully!";

    }

    public String DeleteTransactionByID(Transaction transactionId){
        repository.delete(transactionId);
        return "Transaction is deleted";
    }

    public String updateTransactionbyID(Transaction Tid,Transaction upadeField){
        Transaction existingTransaction = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));

        existingTransaction.setCustomerName( updateTransactionbyID().getCustomerName());
        existingTransaction.setCustomerName( updateTransactionbyID().getCustomerName());
        existingTransaction.setCustomerName( updateTransactionbyID().getCustomerName());


    }



}
