package ait._1.shop.controller;

import ait._1.shop.model.dto.CustomerDTO;
import ait._1.shop.service.interfaces.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    public CustomerDTO save(@RequestBody CustomerDTO dto) {
        return service.save(dto);
    }

    @GetMapping
    public List<CustomerDTO> getAll() {
        return service.getAllActiveCustomers();
    }

    @PutMapping("/{customerId}/add-product/{productId}")
    public void addProductToCustomersCart(
            @PathVariable Long customerId,
            @PathVariable Long productId
    ) {
        service.addProductToCustomersCart(customerId, productId);
    }

    @PutMapping("/{customerId}/update-customer")
    public CustomerDTO updateCustomer(@PathVariable Long customerId, @RequestBody CustomerDTO dto){
        return service.updateCustomerById(customerId, dto);
    }

    @GetMapping("/{customerId}")
    public CustomerDTO getCustomerById(@PathVariable Long customerId){
        return service.getActiveCustomerById(customerId);
    }

    @DeleteMapping("/{customerId}/remove")
    public void removeCustomer(@PathVariable Long customerId){
        service.deleteCustomerById(customerId);
    }
}
