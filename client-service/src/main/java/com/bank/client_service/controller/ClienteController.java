package com.bank.client_service.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bank.client_service.model.Cliente;
import com.bank.client_service.service.ClienteService;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @PostMapping
    public Cliente crear(@RequestBody Cliente cliente){
        return service.guardar(cliente);
    }

    @GetMapping
    public List<Cliente> listar(){
        return service.listar();
    }
}