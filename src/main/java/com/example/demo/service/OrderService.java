package com.example.Demo.service;

import com.example.Demo.dto.OrderDTO;
import com.example.Demo.entity.Order;
import com.example.Demo.exception.ResourceNotFoundException;
import com.example.Demo.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<OrderDTO> findAll() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public OrderDTO findById(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }

    @Transactional
    public OrderDTO create(OrderDTO dto) {
        Order o = toEntity(dto);
        return toDTO(repository.save(o));
    }

    @Transactional
    public OrderDTO update(Long id, OrderDTO dto) {
        Order o = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        o.setCustomerId(dto.customerId());
        o.setProductId(dto.productId());
        o.setQuantity(dto.quantity());
        o.setTotalPrice(dto.totalPrice());
        return toDTO(repository.save(o));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Order not found");
        repository.deleteById(id);
    }

    private OrderDTO toDTO(Order o) {
        return new OrderDTO(o.getId(), o.getCustomerId(), o.getProductId(), o.getQuantity(), o.getTotalPrice());
    }

    private Order toEntity(OrderDTO dto) {
        Order o = new Order();
        o.setCustomerId(dto.customerId());
        o.setProductId(dto.productId());
        o.setQuantity(dto.quantity());
        o.setTotalPrice(dto.totalPrice());
        return o;
    }
}
