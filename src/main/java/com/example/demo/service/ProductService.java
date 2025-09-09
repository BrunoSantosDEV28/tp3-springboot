package com.example.Demo.service;

import com.example.Demo.dto.ProductDTO;
import com.example.Demo.entity.Product;
import com.example.Demo.exception.ResourceNotFoundException;
import com.example.Demo.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<ProductDTO> findAll() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public ProductDTO findById(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    @Transactional
    public ProductDTO create(ProductDTO dto) {
        Product p = toEntity(dto);
        return toDTO(repository.save(p));
    }

    @Transactional
    public ProductDTO update(Long id, ProductDTO dto) {
        Product p = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        p.setSku(dto.sku());
        p.setName(dto.name());
        p.setDescription(dto.description());
        p.setPrice(dto.price());
        p.setStockQuantity(dto.stockQuantity());
        return toDTO(repository.save(p));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Product not found");
        repository.deleteById(id);
    }

    private ProductDTO toDTO(Product p) {
        return new ProductDTO(p.getId(), p.getSku(), p.getName(), p.getDescription(), p.getPrice(), p.getStockQuantity());
    }

    private Product toEntity(ProductDTO dto) {
        Product p = new Product();
        p.setSku(dto.sku());
        p.setName(dto.name());
        p.setDescription(dto.description());
        p.setPrice(dto.price());
        p.setStockQuantity(dto.stockQuantity());
        return p;
    }
}
