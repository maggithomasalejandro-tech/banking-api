package com.ThomasMaggi.banking_api.repository;

import com.ThomasMaggi.banking_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    //JpaRepository<User, Long> hace que al solo extender
    //esta interfaz obtenemos gratis métodos como
    //save(), findById(), findAll(), delete()
}

