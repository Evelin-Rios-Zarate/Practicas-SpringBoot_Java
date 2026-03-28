package com.bank.client_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.client_service.model.Cuenta;

public interface CuentaRepository extends JpaRepository<Cuenta, Long>{

	
}
