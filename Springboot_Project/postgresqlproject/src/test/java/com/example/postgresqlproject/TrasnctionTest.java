package com.example.postgresqlproject;

import com.example.postgresqlproject.Repository.TransactionRepository;
import com.example.postgresqlproject.Entity.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class TrasnctionTest {

    @Autowired
    private TransactionRepository transactionRepository;

    @Test
    public void testtrasction(){
       List<Transaction> Alltransaction= transactionRepository.findAll();
       System.out.println(Alltransaction);
    }
}
