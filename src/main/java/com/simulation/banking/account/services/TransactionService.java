package com.simulation.banking.account.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.simulation.banking.account.models.entities.BankAccounts;
import com.simulation.banking.account.models.entities.Transactions;
import com.simulation.banking.account.models.requests.TransactionRequest;
import com.simulation.banking.account.models.requests.TransferRequest;
import com.simulation.banking.account.repositories.BankAccountRepository;
import com.simulation.banking.account.repositories.TransactionRepository;
import com.simulation.banking.auth.models.entities.Users;
import com.simulation.banking.auth.repositories.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class TransactionService {

    @Autowired
    private BankAccountRepository bankAccountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public void transfer(TransferRequest request){
        BankAccounts from = bankAccountRepository.findFirstByAccountNumber(request.getFromAccountNumber());
        
        if(from.getBalance().compareTo(request.getAmount()) < 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient balance");
        
        BankAccounts to = bankAccountRepository.findFirstByAccountNumber(request.getFromAccountNumber());

        if(from.getAccountNumber().equals(to.getAccountNumber())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot transfer to same account");

        //Transaction
        from.setBalance(substractAmount(from.getBalance(), request.getAmount()));
        to.setBalance(plusAmount(to.getBalance(), request.getAmount()));

        bankAccountRepository.save(from);
        bankAccountRepository.save(to);

        Transactions transaction = new Transactions();
        transaction.setFromAccountNumber(request.getFromAccountNumber());
        transaction.setToAccountNumber(request.getToAccountNumber());
        transaction.setAmount(request.getAmount());
        transaction.setRemark(request.getRemark());

        transactionRepository.save(transaction);

    }

    @Transactional
    public void deposit(TransactionRequest request){
        BankAccounts bankAccount = bankAccountRepository.findFirstByAccountNumber(request.getAccountNumber());
        Users user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));


        if(!bankAccount.getUser().equals(user)) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not allowd");

        bankAccount.setBalance(plusAmount(bankAccount.getBalance(), request.getAmount()));

        bankAccountRepository.save(bankAccount);
        log.info("UPDATE BALANCE SUCCESS {} ");
    }
    
    @Transactional
    public void withdraw(TransactionRequest request){
        BankAccounts bankAccount = bankAccountRepository.findFirstByAccountNumber(request.getAccountNumber());
        Users user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));


        if(!bankAccount.getUser().equals(user)) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not allowd");

        if(bankAccount.getBalance().compareTo(request.getAmount()) < 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient balancce");

        bankAccount.setBalance(substractAmount(bankAccount.getBalance(), request.getAmount()));
        
        bankAccountRepository.save(bankAccount);

        log.info("WITHDRAW BALANCE SUCCESS {} ");
    }

    private Long substractAmount(Long balance, Long amount){
        return balance - amount;
    }

    private Long plusAmount(Long balance, Long amount){
        return balance + amount;
    }
}
