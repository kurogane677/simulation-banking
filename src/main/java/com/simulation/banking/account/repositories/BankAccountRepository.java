package com.simulation.banking.account.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.simulation.banking.account.models.entities.BankAccounts;
import com.simulation.banking.auth.models.entities.Users;

import jakarta.persistence.LockModeType;


@Repository
public interface BankAccountRepository extends JpaRepository<BankAccounts, String> {

    @EntityGraph(attributePaths = "user")
    List<BankAccounts> findByUser(Users user);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT a FROM BankAccounts a WHERE a.accountNumber = :accountNumber")
    BankAccounts findFirstByAccountNumber(@Param("accountNumber") String accountNumber);

    Optional<BankAccounts> findByAccountNumber(String accountNumber);
}
