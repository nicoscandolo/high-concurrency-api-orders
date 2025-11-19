package com.nicoscandolo.orders.repository;


import com.nicoscandolo.orders.domain.Order;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class OrderRepository {

    private final Map<UUID, Order> orders = new ConcurrentHashMap<>();

    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    public Optional<Order> findById(UUID id) {
        return Optional.ofNullable(orders.get(id));
    }

    public Order save(Order order) {
        orders.put(order.getId(), order);
        return order;
    }

    public void delete(UUID id) {
        orders.remove(id);
    }

    public long count() {
        return orders.size();
    }
}
