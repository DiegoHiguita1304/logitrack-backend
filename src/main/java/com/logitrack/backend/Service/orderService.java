package com.logitrack.backend.Service;

import com.logitrack.backend.Model.Order;

import java.util.List;
import java.util.Optional;

public interface orderService {
    Order create(Order order);
    List<Order> getAll();
    Optional<Order> getById(Long id);
    Order update(Long id, Order order);
    void delete(Long id);
}
