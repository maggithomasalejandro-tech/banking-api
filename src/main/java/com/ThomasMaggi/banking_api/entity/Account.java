package com.ThomasMaggi.banking_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String accountNumber;

    @NotNull
    private BigDecimal balance = BigDecimal.ZERO; //Tipo ideal para dinero, evita errores de redondeo

    @ManyToOne //Muchas cuentas pueden pertenecer a un usuario
    @JoinColumn(name = "user_id", nullable = false) //Define la columna que une Account con User
    private User user;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
    private List<Transaction> transactions;
}
