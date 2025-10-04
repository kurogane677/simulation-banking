package com.simulation.banking.account.models.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckBalanceRequest {

    @NotBlank
    private String username;

    @NotBlank
    private String accountNumber;
}
