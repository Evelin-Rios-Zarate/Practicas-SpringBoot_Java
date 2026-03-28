package com.bank.client_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.client_service.model.Cliente;
import com.bank.client_service.repository.ClienteRepository;
/*
 * Servicio de negocio para la entidad Cliente.
 * 
 * Esta clase pertenece a la capa de servicio dentro de la arquitectura por capas.
 * Su responsabilidad principal es contener la lógica de negocio y coordinar
 * las operaciones entre el controlador (Controller) y el repositorio (Repository).
 * 
 * Anotación @Service:
 * - Indica que esta clase es un componente de servicio gestionado por Spring.
 * - Permite que sea inyectada en otras partes del sistema.
 */

@Service
public class ClienteService {
	/*
     * Inyección de dependencias del repositorio de Cliente.
     * 
     * @Autowired:
     * - Spring se encarga de crear la instancia automáticamente.
     * - Evita la necesidad de instanciar manualmente el repositorio.
     */
    @Autowired
    private ClienteRepository repository;
    /*
     * Guarda un cliente en la base de datos.
     * 
     * Este método delega la operación al repositorio, que utiliza Hibernate
     * para persistir la entidad en Oracle Database.
     * 
     * @param cliente Objeto Cliente a guardar
     * @return Cliente persistido (incluye datos generados como ID)
     */
    public Cliente guardar(Cliente cliente){
        return repository.save(cliente);
    }

    /*
     * Obtiene la lista de todos los clientes registrados.
     * 
     * Utiliza el método findAll() proporcionado por JpaRepository,
     * el cual genera automáticamente la consulta SQL mediante Hibernate.
     * 
     * @return Lista de clientes
     */
    public List<Cliente> listar(){
        return repository.findAll();
    }
    
}