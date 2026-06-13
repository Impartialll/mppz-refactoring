package com.rshu.mppz;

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

import java.util.List;
import java.util.Map;

@Controller
public class CustomerController {

	private static final String VIEWS_CUSTOMER_CREATE_OR_UPDATE_FORM = "all/createOrUpdateCustomer";

	private final CustomerService customerService;

	@Autowired
	public CustomerController(CustomerService customerService) {
		this.customerService = customerService;
	}

	@GetMapping("/customers.html")
	public String showCustomerList(@RequestParam(defaultValue = "1") int page, Model model) {
		Pageable pageable = PageRequest.of(page - 1, 5);
		Page<Customer> paginated = customerService.findPaginated(pageable);

		List<Customer> customers = paginated.getContent();
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", paginated.getTotalPages());
		model.addAttribute("totalItems", paginated.getTotalElements());
		model.addAttribute("customerList", customers);

		return "all/customerList";
	}

	@GetMapping({ "/customers" })
	public @ResponseBody Customers showResourcesVetList() {
		Customers customers = new Customers();
		customers.getCustomerList().addAll(customerService.findAll());
		return customers;
	}

	@GetMapping("/customers/{customerId}")
	public ModelAndView showCustomerDetails(@PathVariable("customerId") int customerId) {
		ModelAndView mav = new ModelAndView("all/customerDetails");
		Customer customer = customerService.findById(customerId);
		mav.addObject(customer);
		return mav;
	}

	@GetMapping("/customers/new")
	public String initCreationForm(Map<String, Object> model) {
		Customer customer = new Customer();
		model.put("customer", customer);
		return VIEWS_CUSTOMER_CREATE_OR_UPDATE_FORM;
	}

	@PostMapping("/customers/new")
	public String processCreationForm(Customer customer, BindingResult result) {
		if (result.hasErrors()) {
			return VIEWS_CUSTOMER_CREATE_OR_UPDATE_FORM;
		} else {
			customerService.save(customer);
			return "redirect:/customers/" + customer.getCustomerId();
		}
	}

	@GetMapping("/customers/{customerId}/edit")
	public String initUpdateCustomerForm(@PathVariable("customerId") int customerId, Model model) {
		Customer customer = customerService.findById(customerId);
		model.addAttribute(customer);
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
		return "redirect:/customers/{customerId}";
	}
}