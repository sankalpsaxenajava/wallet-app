package com.example.wallet.service;

import com.example.wallet.entity.Wallet;
import com.example.wallet.exception.InsufficientFundsException;
import com.example.wallet.exception.WalletNotFoundException;
import com.example.wallet.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Transactional
    public void processOperation(UUID walletId, String operationType, Long amount) {
        Wallet wallet = walletRepository.findById(walletId)
                .orElseGet(() -> {
                    Wallet newWallet = new Wallet(walletId);
                    return walletRepository.save(newWallet);
                });

        if ("DEPOSIT".equals(operationType)) {
            wallet.deposit(amount);
        } else if ("WITHDRAW".equals(operationType)) {
            try {
                wallet.withdraw(amount);
            } catch (IllegalArgumentException e) {
                throw new InsufficientFundsException();
            }
        }

        walletRepository.save(wallet);
    }

    @Transactional(readOnly = true)
    public Long getBalance(UUID walletId) {
        return walletRepository.findById(walletId)
                .orElseThrow(WalletNotFoundException::new)
                .getBalance();
    }
}