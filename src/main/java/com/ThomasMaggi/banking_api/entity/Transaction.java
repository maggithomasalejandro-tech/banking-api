package com.ThomasMaggi.banking_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private BigDecimal amount;

    @Enumerated(EnumType.STRING) //Guarda el enum como texto en la BD (ej: "Deposit")
    private TransactionType type;

    private LocalDateTime createdAt = LocalDateTime.now(); //Guarda la fecha y hora exacta de la transacción

    private String description;

    @ManyToOne
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    public enum TransactionType { //Define los tipos de transacción posibles
        DEPOSIT,
        WITHDRAWAL,
        TRANSFER
    }
}
