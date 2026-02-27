package org.example.itkspringmvcobjectmapper.controller;

import lombok.RequiredArgsConstructor;
import org.example.itkspringmvcobjectmapper.exception.JsonProcessingException;
import org.example.itkspringmvcobjectmapper.model.Customer;
import org.example.itkspringmvcobjectmapper.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;
    private final ObjectMapper objectMapper;

    @PostMapping("/create")
    public ResponseEntity<String> create (@Validated @RequestBody String request) {
        try {
            Customer customer = objectMapper.readValue(request, Customer.class);
            Customer saveCustomer = customerService.save(customer);
            return ResponseEntity.ok(objectMapper.writeValueAsString(saveCustomer));
        } catch (JsonProcessingException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        customerService.delete(id);
        return ResponseEntity.ok().build();
    }
}
