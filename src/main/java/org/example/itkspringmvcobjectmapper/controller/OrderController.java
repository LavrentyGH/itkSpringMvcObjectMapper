package org.example.itkspringmvcobjectmapper.controller;

import com.fasterxml.jackson.annotation.JsonView;
import lombok.RequiredArgsConstructor;
import org.example.itkspringmvcobjectmapper.exception.JsonProcessingException;
import org.example.itkspringmvcobjectmapper.model.Order;
import org.example.itkspringmvcobjectmapper.model.Product;
import org.example.itkspringmvcobjectmapper.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@RestController
@RequestMapping("api/v1/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    private final ObjectMapper objectMapper;

    @PostMapping("/create")
    public ResponseEntity<String> create (@Validated  @RequestBody String request) {
        try {
            Order order = objectMapper.readValue(request, Order.class);
            Order savsOrder = orderService.create(order);
            return ResponseEntity.ok(objectMapper.writeValueAsString(savsOrder));
        } catch (JsonProcessingException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getByIdWithOrder(@PathVariable Long id) {
        try {
            Order order = orderService.findById(id);
            return ResponseEntity.ok(objectMapper.writeValueAsString(order));
        }catch (JsonProcessingException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
