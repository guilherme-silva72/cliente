package com.cliente.cliente.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cliente.cliente.entities.Cliente;


public interface ClienteRepository extends JpaRepository<Cliente, Long> {


}
