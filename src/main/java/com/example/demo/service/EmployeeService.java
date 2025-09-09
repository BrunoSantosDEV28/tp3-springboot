package com.example.Demo.service;

import com.example.Demo.dto.EmployeeDTO;
import com.example.Demo.entity.Employee;
import com.example.Demo.exception.ResourceNotFoundException;
import com.example.Demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<EmployeeDTO> findAll() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public EmployeeDTO findById(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }

    @Transactional
    public EmployeeDTO create(EmployeeDTO dto) {
        Employee e = toEntity(dto);
        return toDTO(repository.save(e));
    }

    @Transactional
    public EmployeeDTO update(Long id, EmployeeDTO dto) {
        Employee e = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        e.setName(dto.name());
        e.setEmail(dto.email());
        e.setRole(dto.role());
        e.setSalary(dto.salary());
        return toDTO(repository.save(e));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Employee not found");
        repository.deleteById(id);
    }

    private EmployeeDTO toDTO(Employee e) {
        return new EmployeeDTO(e.getId(), e.getName(), e.getEmail(), e.getRole(), e.getSalary());
    }

    private Employee toEntity(EmployeeDTO dto) {
        Employee e = new Employee();
        e.setName(dto.name());
        e.setEmail(dto.email());
        e.setRole(dto.role());
        e.setSalary(dto.salary());
        return e;
    }
}
