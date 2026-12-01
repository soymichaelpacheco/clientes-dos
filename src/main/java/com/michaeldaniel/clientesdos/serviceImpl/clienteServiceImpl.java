package com.michaeldaniel.clientesdos.serviceImpl;

import com.michaeldaniel.clientesdos.model.Cliente;
import com.michaeldaniel.clientesdos.repository.ClienteRepository;
import com.michaeldaniel.clientesdos.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class clienteServiceImpl implements ClienteService {
    @Autowired
    private ClienteRepository repository;

    @Override
    public List<Cliente> listar() {
        return repository.findAll();
    }

    @Override
    public Cliente guardar(Cliente cliente){
        return repository.save(cliente);
    }

    @Override
    public Cliente buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    @Override
    public Cliente actualizar(Long id, Cliente cliente) {
        Cliente c=repository.findById(id).orElse(null);

        if(c!= null){
            c.setNombres(cliente.getNombres());
            c.setCorreo(cliente.getCorreo());
            c.setTelefono(cliente.getTelefono());

            return repository.save(c);
        }
        return null;
    }

    @Override
    public void eliminar(Long id){
        repository.deleteById(id);
    }
}
