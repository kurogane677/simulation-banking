package com.simulation.banking.auth.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.simulation.banking.auth.models.entities.JwtMetadatas;

@Repository
public interface JwtRepository extends JpaRepository<JwtMetadatas, String> {

}
