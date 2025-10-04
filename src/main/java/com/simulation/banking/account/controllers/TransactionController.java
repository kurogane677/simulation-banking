package com.simulation.banking.account.controllers;

import javax.xml.crypto.dsig.TransformService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.simulation.banking.account.models.requests.TransactionRequest;
import com.simulation.banking.account.models.requests.TransferRequest;
import com.simulation.banking.account.services.TransactionService;
import com.simulation.banking.commons.models.responses.WebResponse;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping(
        path = "/transfer",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<String> transferAmount(@RequestBody TransferRequest request) {
        transactionService.transfer(request);
        
        return WebResponse.<String>builder().message("Transfer success!").build();
    }

    @PostMapping(
        path = "/deposit",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<String> depositAmount(@RequestBody TransactionRequest request) {
        transactionService.deposit(request);
        
        return WebResponse.<String>builder().message("Deposit success!").build();
    }

    @PostMapping(
        path = "/withdraw",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<String> withdrawAmount(@RequestBody TransactionRequest request) {
        transactionService.withdraw(request);
        
        return WebResponse.<String>builder().message("Withdraw success!").build();
    }
    
}
