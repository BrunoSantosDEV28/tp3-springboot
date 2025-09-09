package com.example.Demo.service;

import com.example.Demo.dto.CustomerDTO;
import com.example.Demo.entity.Customer;
import com.example.Demo.exception.ResourceNotFoundException;
import com.example.Demo.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<CustomerDTO> findAll() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public CustomerDTO findById(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
    }

    @Transactional
    public CustomerDTO create(CustomerDTO dto) {
        Customer c = toEntity(dto);
        return toDTO(repository.save(c));
    }

    @Transactional
    public CustomerDTO update(Long id, CustomerDTO dto) {
        Customer c = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        c.setName(dto.name());
        c.setEmail(dto.email());
        c.setPhone(dto.phone());
        c.setAddress(dto.address());
        return toDTO(repository.save(c));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Customer not found");
        repository.deleteById(id);
    }

    private CustomerDTO toDTO(Customer c) {
        return new CustomerDTO(c.getId(), c.getName(), c.getEmail(), c.getPhone(), c.getAddress());
    }

    private Customer toEntity(CustomerDTO dto) {
        Customer c = new Customer();
        c.setName(dto.name());
        c.setEmail(dto.email());
        c.setPhone(dto.phone());
        c.setAddress(dto.address());
        return c;
    }
}
