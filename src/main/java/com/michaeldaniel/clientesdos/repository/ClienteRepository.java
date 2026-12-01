package com.michaeldaniel.clientesdos.repository;

import com.michaeldaniel.clientesdos.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
