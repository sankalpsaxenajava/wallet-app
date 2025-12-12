package com.example.wallet.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "wallet")
public class Wallet {

    @Id
    private UUID id;

    @Column(nullable = false)
    private Long balance = 0L;

    public Wallet() {}

    public Wallet(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    public Long getBalance() {
        return balance;
    }

    public void deposit(Long amount) {
        this.balance += amount;
    }

    public void withdraw(Long amount) {
        if (this.balance < amount) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        this.balance -= amount;
    }
}