package com.michaeldaniel.clientesdos.controller;

import com.michaeldaniel.clientesdos.model.Cliente;
import com.michaeldaniel.clientesdos.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.naming.Binding;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    @Autowired
    private ClienteService service;

    @GetMapping
    public List<Cliente> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public Cliente buscar(@PathVariable Long id){
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<?> guardar(
            @Valid @RequestBody Cliente cliente,
            BindingResult result){
        if(result.hasErrors()){
            List <String> errores=new ArrayList<>();
            result.getFieldErrors().forEach(error -> {
                errores.add(
                        error.getField()
                        +" : "
                        +error.getDefaultMessage());
            });
            return ResponseEntity.badRequest().body(errores);
        }
        return ResponseEntity.ok(service.guardar(cliente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Cliente cliente,
            BindingResult result){
        if(result.hasErrors()){
            List<String> errores = new ArrayList<>();
            result.getFieldErrors().forEach(error -> {
                errores.add(
                        error.getField()
                        +" : "
                        +error.getDefaultMessage());
            });
            return ResponseEntity.badRequest().body(errores);
        }
        return ResponseEntity.ok(service.actualizar(id,cliente));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar((id));
    }
}
