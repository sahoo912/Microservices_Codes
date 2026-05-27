package com.example.streams.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.streams.model.OrderEvents;
 
public interface OrderEventRepository extends JpaRepository<OrderEvents,String> {
 
}
