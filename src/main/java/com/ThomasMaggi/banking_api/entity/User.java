package com.ThomasMaggi.banking_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity //Le dice a JPA que esta clase es una tabla en la BD
@Table(name = "users") //Define el nombre de la tabla
public class User {

    @Id //Esta es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) //El ID se genera automáticamente
    private Long id;

    @NotBlank
    private String name;

    @Email
    @NotBlank
    @Column(unique = true)
    private String email;

    @NotBlank
    private String password;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL) //Un usuario puede tener varias cuentas
    private List<Account> accounts;
}
