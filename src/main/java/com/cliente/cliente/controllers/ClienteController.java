package com.cliente.cliente.controllers;

import com.cliente.cliente.dto.ClienteDTO;
import com.cliente.cliente.entities.Cliente;
import com.cliente.cliente.services.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/cliente")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @GetMapping(value = "/{id}")
    public ResponseEntity<ClienteDTO> findById(@PathVariable Long id) {

        ClienteDTO clienteDTO = service.findById(id);

        return ResponseEntity.ok(clienteDTO);
    }

    @GetMapping()
    public ResponseEntity<Page<ClienteDTO>> findAll(Pageable pageable) {

        Page<ClienteDTO> clienteDTOs = service.findAll(pageable);
        return ResponseEntity.ok(clienteDTOs);
    }

    @PostMapping
    public ResponseEntity<ClienteDTO> insert(@Valid @RequestBody ClienteDTO dto) {

        // Log simples para debug
        System.out.println("POST /cliente chamado!");
        System.out.println("Recebido DTO: " + dto.getNome() + ", CPF: " + dto.getCpf() + ", Income: " + dto.getIncome() + ", BirthDate: " + dto.getBirthDate() + ", Children: " + dto.getChildren());

        dto = service.insert(dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(dto.getId()).toUri();

        System.out.println("Cliente inserido com ID: " + dto.getId());

        return ResponseEntity.created(uri).body(dto);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }


    @PutMapping(value = "/{id}")
    public ResponseEntity <ClienteDTO> update(@PathVariable Long id, @Valid @RequestBody ClienteDTO dto) {

        ClienteDTO clienteDTO = service.update(id, dto);

        return ResponseEntity.ok(clienteDTO);
    }
}
