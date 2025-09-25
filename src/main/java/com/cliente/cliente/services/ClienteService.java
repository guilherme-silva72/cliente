package com.cliente.cliente.services;


import com.cliente.cliente.dto.ClienteDTO;
import com.cliente.cliente.entities.Cliente;
import com.cliente.cliente.repositories.ClienteRepository;
import com.cliente.cliente.services.exception.DataBaseException;
import com.cliente.cliente.services.exception.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    @Transactional(readOnly = true)
    public ClienteDTO findById(Long id) {


        Cliente cliente = repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Cliente not found with id " + id));
        return new ClienteDTO(cliente);
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Recurso não encontrado");
        }
        try {
            repository.deleteById(id);
        }
        catch (DataIntegrityViolationException e) {
            throw new DataBaseException("Falha de integridade referencial");
        }
    }


    @Transactional(readOnly = true)
    public Page<ClienteDTO> findAll(Pageable pageable) {
        Page<Cliente> result = repository.findAll(pageable);
        return result.map(x -> new ClienteDTO(x));
    }

    @Transactional
    public ClienteDTO update(Long id, ClienteDTO dto) {

        try{
            Cliente entity = repository.getReferenceById(id);
            CopyDTOToEntity(dto, entity);

            entity = repository.save(entity);
            return new ClienteDTO(entity);}
        catch(EntityNotFoundException e){
            throw new ResourceNotFoundException("Recurso não encontrado");
        }
    }

    private void CopyDTOToEntity(ClienteDTO dto, Cliente entity) {

        entity.setNome(dto.getNome());
        entity.setCpf(dto.getCpf());
        entity.setChildren(dto.getChildren());
        entity.setBirthDate(dto.getBirthDate());
        entity.setIncome(dto.getIncome());

    }

    @Transactional
    public ClienteDTO insert(ClienteDTO dto) {
        Cliente entity = new Cliente();
        CopyDTOToEntity(dto, entity);
        entity = repository.save(entity);
        return new ClienteDTO(entity);
    }}



