package ait._1.shop.service;

import ait._1.shop.model.dto.CustomerDTO;
import ait._1.shop.model.entity.Cart;
import ait._1.shop.model.entity.Customer;
import ait._1.shop.model.entity.Product;
import ait._1.shop.repository.CustomerRepository;
import ait._1.shop.service.interfaces.CustomerService;
import ait._1.shop.service.interfaces.ProductService;
import ait._1.shop.service.mapping.CustomerMappingService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final CustomerMappingService mappingService;
    private final ProductService productService;

    public CustomerServiceImpl(CustomerRepository repository, CustomerMappingService mappingService, ProductService productService) {
        this.repository = repository;
        this.mappingService = mappingService;
        this.productService = productService;
    }

    @Override
    @Transactional
    public CustomerDTO save(CustomerDTO dto) {
        Customer entity = mappingService.mapDtoToEntity(dto);

        Cart cart = new Cart();
        cart.setCustomer(entity);
        entity.setCart(cart);

        repository.save(entity);
        return mappingService.mapEntityToDto(entity);
    }

    @Override
    public CustomerDTO getActiveCustomerById(Long customerId) {
        return repository.findById(customerId)
                .filter(Customer::isActive)
                .map(mappingService::mapEntityToDto)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
    }

    @Override
    public CustomerDTO updateCustomerById(Long customerId, CustomerDTO dto) {
        Customer customer = repository.findById(customerId)
                .orElseThrow(
                () -> new IllegalArgumentException("Customer not found")
        );
        customer.setName(dto.getName());
        repository.save(customer);
        return mappingService.mapEntityToDto(customer);


    }

    @Override
    public void deleteCustomerById(Long customerId) {
        Customer customer = repository.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        customer.setActive(false);
        save(mappingService.mapEntityToDto(customer));
    }

    @Override
    public List<CustomerDTO> getAllActiveCustomers() {
        return repository.findAll()
                .stream()
                .filter(Customer::isActive)
                .map(mappingService::mapEntityToDto)
                .toList();
    }

    private Customer getActiveCustomerByIdFromRepository(Long id) {
        return repository.findById(id)
                .filter(Customer::isActive)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
    }

    @Override
    @Transactional
    public void addProductToCustomersCart(Long customerId, Long productId) {
        Customer customer = getActiveCustomerByIdFromRepository(customerId);
        Product product = productService.getEntityById(productId);
        customer.getCart().getProducts().add(product);
    }
}
