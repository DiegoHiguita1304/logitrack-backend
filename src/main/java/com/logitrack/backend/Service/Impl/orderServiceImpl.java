package com.logitrack.backend.Service.Impl;

import com.logitrack.backend.Model.Order;
import com.logitrack.backend.Repository.orderRepository;
import com.logitrack.backend.Service.orderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class orderServiceImpl implements orderService {

    @Autowired
    private orderRepository repository;

    @Override
    public Order create(Order order) {
        return repository.save(order);
    }

    @Override
    public List<Order> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Order> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Order update(Long id, Order updatedOrder) {
        return repository.findById(id).map(existingOrder -> {
            existingOrder.setProductName(updatedOrder.getProductName());
            existingOrder.setStatus(updatedOrder.getStatus());
            existingOrder.setDestination(updatedOrder.getDestination());
            existingOrder.setCreatedDate(updatedOrder.getCreatedDate());
            return repository.save(existingOrder);
        }).orElseThrow(() -> new RuntimeException("Order not found with ID: " + id));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
