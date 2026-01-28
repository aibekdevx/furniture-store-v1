package com.example.demo.repository;

import com.example.demo.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT o FROM Order o LEFT JOIN FETCH o.products WHERE o.clientEmail = :email")
    List<Order> findByClientEmailWithProducts(@Param("email") String email);
    List<Order> findByClientEmail(String email);
}

