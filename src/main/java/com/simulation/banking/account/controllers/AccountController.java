package com.simulation.banking.account.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

import com.simulation.banking.account.models.requests.CheckBalanceRequest;
import com.simulation.banking.account.models.requests.CreateBankAccountRequest;
import com.simulation.banking.account.models.responses.BankAccountResponse;
import com.simulation.banking.account.services.AccountService;
import com.simulation.banking.commons.models.responses.WebResponse;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/account")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PreAuthorize("hasRole('ROLE_USER')")
    @PostMapping(
        path = "/create",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
        )
    public WebResponse<BankAccountResponse> createBankAccount(@RequestBody CreateBankAccountRequest request) {
        return WebResponse.<BankAccountResponse>builder().data(accountService.createBankAccount(request)).message("Create account success!").build();
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_USER')")
    public WebResponse<List<BankAccountResponse>> getAllBankAccount(@RequestParam String username) {
        return WebResponse.<List<BankAccountResponse>>builder().data(accountService.findAllBankAccount(username)).message("Success!").build();
    }

    @PostMapping(
        path = "/balance",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    @PreAuthorize("hasRole('ROLE_USER')")
    public WebResponse<BankAccountResponse> checkBalanceAccount(@RequestBody CheckBalanceRequest request) {
        return WebResponse.<BankAccountResponse>builder().data(accountService.checkBalance(request)).message("Success!").build();
    }
    
    
    
}
