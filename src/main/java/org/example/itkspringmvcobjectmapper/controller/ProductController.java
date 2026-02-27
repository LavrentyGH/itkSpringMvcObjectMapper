package org.example.itkspringmvcobjectmapper.controller;

import lombok.RequiredArgsConstructor;
import org.example.itkspringmvcobjectmapper.dto.ProductResponse;
import org.example.itkspringmvcobjectmapper.exception.JsonProcessingException;
import org.example.itkspringmvcobjectmapper.model.Product;
import org.example.itkspringmvcobjectmapper.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    private final ObjectMapper objectMapper;

    @PostMapping("/create")
    public ResponseEntity<String> create (@Validated @RequestBody String request) {
        try {
            Product product = objectMapper.readValue(request, Product.class);
            Product saveProduct = productService.save(product);
            String responseJsonProduct = objectMapper.writeValueAsString(saveProduct);
            return ResponseEntity.status(HttpStatus.CREATED).body(responseJsonProduct);
        } catch (JsonProcessingException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/products")
    public ResponseEntity<String> getAllProducts() {
        try {
            List<Product> products = productService.findAll();
            String json = objectMapper.writeValueAsString(products);
            return ResponseEntity.ok(json);
        } catch (JsonProcessingException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error serializing products: " + e.getMessage());
        }
    }

    @GetMapping("{/id}")
    public ResponseEntity<String> getProductById(@PathVariable Long id) {
        try {
            Product product = productService.findById(id);
            String json = objectMapper.writeValueAsString(product);
            return ResponseEntity.ok(json);
        } catch (JsonProcessingException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error serializing product: " + e.getMessage());
        }
    }


    @PutMapping()
    public ResponseEntity<String> update(@Validated @RequestBody String request ) {
        try {
            Product product = objectMapper.readValue(request, Product.class);
            Product saveProduct = productService.update(product);
            String responseJsonProduct = objectMapper.writeValueAsString(saveProduct);
            return ResponseEntity.ok(responseJsonProduct);
        } catch (JsonProcessingException e ) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error serializing product: " + e.getMessage());
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok().build();
    }
}
