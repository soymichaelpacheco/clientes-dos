package com.michaeldaniel.clientesdos.service;

import com.michaeldaniel.clientesdos.model.Cliente;

import java.util.List;

public interface ClienteService {
    List<Cliente> listar();
    Cliente guardar(Cliente cliente);
    Cliente buscar(Long id);
    Cliente actualizar(Long id, Cliente cliente);
    void eliminar(Long id);
}
