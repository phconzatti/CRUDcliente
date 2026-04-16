package com.example.CRUDcliente.repositories;

import com.example.CRUDcliente.entities.Client;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long>{
    
}
