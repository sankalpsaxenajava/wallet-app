package com.example.wallet;

import com.example.wallet.service.WalletService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class WalletServiceConcurrencyTest {

    @Autowired
    private WalletService walletService;

    @Test
    void shouldHandleConcurrentDepositsCorrectly() throws InterruptedException {
        UUID walletId = UUID.randomUUID();
        int threads = 100;
        long amountPerDeposit = 10L;

        ExecutorService executor = Executors.newFixedThreadPool(threads);
        CountDownLatch latch = new CountDownLatch(threads);

        for (int i = 0; i < threads; i++) {
            executor.submit(() -> {
                try {
                    walletService.processOperation(walletId, "DEPOSIT", amountPerDeposit);
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        long finalBalance = walletService.getBalance(walletId);
        assertEquals(threads * amountPerDeposit, finalBalance);
    }
}