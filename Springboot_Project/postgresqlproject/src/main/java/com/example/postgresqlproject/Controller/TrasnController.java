package com.example.postgresqlproject.Controller;

import com.example.postgresqlproject.Entity.Transaction;
import com.example.postgresqlproject.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Transactions")

public class TrasnController {


    @Autowired
    private TransactionService service;

    @GetMapping
    public List<Transaction> AllTransaction() {
        return service.getAllTrans();

    }
    @PostMapping("/newTransaction")
    public String InsertTransaction(@RequestBody Transaction newTransaction){
       return   service.addTransaction(newTransaction) ;

    }
    @DeleteMapping("/deleteRecord/{transactionId}")
    public String DeleteTransactionByID(@PathVariable Transaction transactionId){
       return service.DeleteTransactionByID(transactionId);
    }

    public String updateRecordbyID(@PathVariable Transaction Tid, @RequestBody Transaction updateFields){
        return  service.updateTransactionbyID(Tid,updateFields);
    }



}
