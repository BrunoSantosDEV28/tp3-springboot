package com.example.Demo.service;

import com.example.Demo.dto.SupplierDTO;
import com.example.Demo.entity.Supplier;
import com.example.Demo.exception.ResourceNotFoundException;
import com.example.Demo.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SupplierService {

    private final SupplierRepository repository;

    public SupplierService(SupplierRepository repository) {
        this.repository = repository;
    }

    public List<SupplierDTO> findAll() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public SupplierDTO findById(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));
    }

    @Transactional
    public SupplierDTO create(SupplierDTO dto) {
        Supplier s = toEntity(dto);
        return toDTO(repository.save(s));
    }

    @Transactional
    public SupplierDTO update(Long id, SupplierDTO dto) {
        Supplier s = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));
        s.setName(dto.name());
        s.setEmail(dto.email());
        s.setPhone(dto.phone());
        s.setAddress(dto.address());
        return toDTO(repository.save(s));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Supplier not found");
        repository.deleteById(id);
    }

    private SupplierDTO toDTO(Supplier s) {
        return new SupplierDTO(s.getId(), s.getName(), s.getEmail(), s.getPhone(), s.getAddress());
    }

    private Supplier toEntity(SupplierDTO dto) {
        Supplier s = new Supplier();
        s.setName(dto.name());
        s.setEmail(dto.email());
        s.setPhone(dto.phone());
        s.setAddress(dto.address());
        return s;
    }
}
