package com.bank.client_service.model;

import jakarta.persistence.*;

@Entity
@Table(name ="CUENTA")
public class Cuenta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "CLIENTE_ID")
	private Long clienteId;
	
	private Double saldo;
	private String tipo;
	public Cuenta() {}
	
	public Long getId() {return id;}
	public void sedId(Long id) {this.id = id; }
	
	public Long getClienteId() {return clienteId; }
	public void sedClienteId(Long clienteId) {this.clienteId =clienteId;}
	
	public Double getSaldo() {return saldo; }
	public void sedSaldo(Double saldo) {this.saldo = saldo; }
	
	public String getTipo() {return tipo;}
	public void setTipo(String tipo) {this.tipo = tipo;}	
	
}
