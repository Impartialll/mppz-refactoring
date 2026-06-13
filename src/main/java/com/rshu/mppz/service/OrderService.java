package com.rshu.mppz.service;

import com.rshu.mppz.Order;
import com.rshu.mppz.Customer;

public interface OrderService {
    Order findById(Integer id);

    void saveOrderForCustomer(Order order, Customer customer);
}