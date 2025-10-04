package com.simulation.banking.account.models.requests;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransferRequest {

    @NotBlank
    private String fromAccountNumber;
    
    @NotBlank
    private String toAccountNumber;

    @NonNull
    @Min(value = 100)
    private Long amount;

    private String remark;
}
