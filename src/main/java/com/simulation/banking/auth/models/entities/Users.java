package com.simulation.banking.auth.models.entities;

import java.util.List;
import java.util.Set;

import com.simulation.banking.account.models.entities.BankAccounts;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @NotBlank
    @Column(unique = true)
    private String username;

    @NotBlank
    private String password;
    
    @Email
    @NotBlank
    @Column(unique = true)
    private String email;

    @NotBlank
    private String fullName;

    @OneToMany(mappedBy = "user")
    private List<JwtMetadatas> jwtMetadatas;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "user_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "rold_id")
    )
    private Set<Roles> roles;

    @OneToMany(mappedBy = "user")
    private List<BankAccounts> bankAccounts;
}
