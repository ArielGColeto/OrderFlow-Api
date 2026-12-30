package com.orderflow.api.cliente.repository;

import com.orderflow.api.cliente.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long>
{

}
