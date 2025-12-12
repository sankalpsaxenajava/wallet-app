package com.example.wallet.dto;

import jakarta.validation.constraints.*;
import java.util.UUID;

public record WalletOperationRequest(
        @NotNull UUID walletId,
        @Pattern(regexp = "DEPOSIT|WITHDRAW") String operationType,
        @Positive Long amount
) {}