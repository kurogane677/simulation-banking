package com.simulation.banking.account.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.simulation.banking.account.models.entities.BankAccounts;
import com.simulation.banking.account.models.requests.CheckBalanceRequest;
import com.simulation.banking.account.models.requests.CreateBankAccountRequest;
import com.simulation.banking.account.models.responses.BankAccountResponse;
import com.simulation.banking.account.repositories.BankAccountRepository;
import com.simulation.banking.auth.models.entities.Users;
import com.simulation.banking.auth.repositories.UserRepository;
import com.simulation.banking.commons.utils.ValidationService;
import com.simulation.banking.utilities.account.GenerateBankAccount;

@Service
public class AccountService {

    @Autowired
    private BankAccountRepository bankAccountRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ValidationService validationService;

    @Transactional
    public BankAccountResponse createBankAccount(CreateBankAccountRequest request){
        validationService.validate(request);

        Users user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        BankAccounts bankAccount = new BankAccounts();
        bankAccount.setAccountName(request.getAccountName());
        bankAccount.setAccountNumber(new GenerateBankAccount().createBankNumber());
        bankAccount.setBalance(0L);
        bankAccount.setUser(user);

        bankAccountRepository.save(bankAccount);

        return BankAccountResponse.builder()
                .accountName(bankAccount.getAccountName())
                .accountNumber(bankAccount.getAccountNumber())
                .balance(bankAccount.getBalance())
                .build();
    }

    @Transactional(readOnly = true)
    public List<BankAccountResponse> findAllBankAccount(String username){

        Users user = userRepository.findByUsername(username).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        
        return bankAccountRepository.findByUser(user)
                .stream()
                .map(bankAccount -> new BankAccountResponse(
                    bankAccount.getAccountNumber(),
                    bankAccount.getAccountName(),
                    bankAccount.getBalance()
                ))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public BankAccountResponse checkBalance(CheckBalanceRequest request){
        BankAccounts bankAccount = bankAccountRepository.findByAccountNumber(request.getAccountNumber()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account number not found"));

        Users user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if(!bankAccount.getUser().equals(user)) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not allowed");

        return BankAccountResponse.builder()
            .accountName(bankAccount.getAccountName())
            .accountNumber(bankAccount.getAccountNumber())
            .balance(bankAccount.getBalance())
            .build();
    }
}
