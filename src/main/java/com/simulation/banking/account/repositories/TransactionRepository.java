package com.simulation.banking.account.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.simulation.banking.account.models.entities.Transactions;

@Repository
public interface TransactionRepository extends JpaRepository<Transactions, String> {

}
