package com.example.postgresqlproject.Entity;

import jakarta.persistence.*;
import lombok.ToString;

import java.util.Date;

@Entity
@Table(name = "transactions" )
@ToString
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;
    private String customerName;
    private String accountNumber;
    private Double amount;
    private String transactionType;
    private Date transaction_date;

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public void setTransaction_date(Date transaction_date) {
        this.transaction_date = transaction_date;
    }

    //getter and setter for this
    public Long getTransactionId() {
        return transactionId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public Double getAmount() {
        return amount;
    }

    public Date getTransaction_date() {
        return transaction_date;
    }


}

