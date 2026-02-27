package org.example.itkspringmvcobjectmapper.service;

import lombok.RequiredArgsConstructor;
import org.example.itkspringmvcobjectmapper.model.Order;
import org.example.itkspringmvcobjectmapper.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerService customerService;
    private final ProductService productService;

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    @Transactional
    public Order save(Order order, Long customerId, List<Long> productIds) {
        Customer customer = customerService.findById(customerId);
        List<Product> products = productIds.stream()
                .map(productService::findById)
                .toList();

        order.setCustomer(customer);
        order.setProducts(products);
        return orderRepository.save(order);
    }

    @Transactional
    public Order addProducts(Long orderId, List<Long> productIds) {
        Order order = findById(orderId);
        List<Product> products = productIds.stream()
                .map(productService::findById)
                .toList();
        order.getProducts().addAll(products);
        return orderRepository.save(order);
    }

    @Transactional
    public void delete(Long id) {
        Order order = findById(id);
        orderRepository.delete(order);
    }

    @Transactional
    public Order create(Order request) {
        return orderRepository.save(request);
    }
}
