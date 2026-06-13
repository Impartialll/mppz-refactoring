package com.rshu.mppz.controller.web;

import com.rshu.mppz.Customer;
import com.rshu.mppz.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

@Controller
public class CustomerWebController {

    private static final String VIEWS_CUSTOMER_CREATE_OR_UPDATE_FORM = "all/createOrUpdateCustomer";

    private final CustomerService customerService;

    @Autowired
    public CustomerWebController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping({ "/customers", "/customers.html" })
    public String showCustomerList(@RequestParam(defaultValue = "1") int page, Model model) {
        Pageable pageable = PageRequest.of(page - 1, 5);
        Page<Customer> paginated = customerService.findPaginated(pageable);

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", paginated.getTotalPages());
        model.addAttribute("totalItems", paginated.getTotalElements());
        model.addAttribute("customerList", paginated.getContent());

        return "all/customerList";
    }

    @GetMapping("/customers/{customerId}")
    public ModelAndView showCustomerDetails(@PathVariable("customerId") int customerId) {
        ModelAndView mav = new ModelAndView("all/customerDetails");
        mav.addObject("customer", customerService.findById(customerId));
        return mav;
    }

    @GetMapping("/customers/new")
    public String initCreationForm(Map<String, Object> model) {
        model.put("customer", new Customer());
        return VIEWS_CUSTOMER_CREATE_OR_UPDATE_FORM;
    }

    @PostMapping("/customers/new")
    public String processCreationForm(Customer customer, BindingResult result) {
        if (result.hasErrors()) {
            return VIEWS_CUSTOMER_CREATE_OR_UPDATE_FORM;
        }
        customerService.save(customer);
        return "redirect:/customers/" + customer.getCustomerId();
    }

    @GetMapping("/customers/{customerId}/edit")
    public String initUpdateCustomerForm(@PathVariable("customerId") int customerId, Model model) {
        model.addAttribute("customer", customerService.findById(customerId));
        return VIEWS_CUSTOMER_CREATE_OR_UPDATE_FORM;
    }

    @PostMapping("/customers/{customerId}/edit")
    public String processUpdateCustomerForm(Customer customer, BindingResult result,
            @PathVariable("customerId") int customerId) {
        if (result.hasErrors()) {
            return VIEWS_CUSTOMER_CREATE_OR_UPDATE_FORM;
        }
        customer.setCustomerId(customerId);
        customerService.save(customer);
        return "redirect:/customers/" + customerId;
    }
}