package com.rshu.mppz.service.impl;

import com.rshu.mppz.Order;
import com.rshu.mppz.Customer;
import com.rshu.mppz.OrderRepository;
import com.rshu.mppz.CustomerRepository;
import com.rshu.mppz.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    @Autowired
    public OrderServiceImpl(OrderRepository orderRepository, CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Order findById(Integer id) {
        return orderRepository.findById(id);
    }

    @Override
    @Transactional
    public void saveOrderForCustomer(Order order, Customer customer) {
        Customer existingCustomer = customerRepository.findById(customer.getCustomerId());
        order.setCustomer(existingCustomer);
        orderRepository.save(order);
    }
}