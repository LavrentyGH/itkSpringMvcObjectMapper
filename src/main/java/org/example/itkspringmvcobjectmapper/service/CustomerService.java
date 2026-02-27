package org.example.itkspringmvcobjectmapper.service;

import lombok.RequiredArgsConstructor;
import org.example.itkspringmvcobjectmapper.model.Customer;
import org.example.itkspringmvcobjectmapper.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustomerService {
    private final CustomerRepository customerRepository;


    @Transactional
    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    @Transactional
    public void delete(Long id) {
        Customer customer = customerRepository.findById(id);
        customerRepository.delete(customer);
    }
}

