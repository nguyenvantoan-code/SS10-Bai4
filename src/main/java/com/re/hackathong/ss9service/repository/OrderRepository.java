package com.re.hackathong.ss9service.repository;

import com.re.hackathong.ss9service.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository
        extends JpaRepository<Order, Long> {
}