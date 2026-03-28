package com.bank.client_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.client_service.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}