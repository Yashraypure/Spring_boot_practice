package com.example.postgresqlproject.Repository;
import  com.example.postgresqlproject.Entity.Transaction;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>{

}
