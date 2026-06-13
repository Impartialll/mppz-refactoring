package com.rshu.mppz.service;

import com.rshu.mppz.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface CustomerService {
    Page<Customer> findPaginated(Pageable pageable);

    List<Customer> findAll();

    Customer findById(Integer id);

    void save(Customer customer);
}