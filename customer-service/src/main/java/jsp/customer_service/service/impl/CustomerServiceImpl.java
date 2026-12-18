package jsp.customer_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import jsp.customer_service.dto.request.CustomerRequest;
import jsp.customer_service.dto.response.CustomerResponse;
import jsp.customer_service.entity.Customer;
import jsp.customer_service.mapper.CustomerMapper;
import jsp.customer_service.repository.CustomerRepository;
import jsp.customer_service.service.CustomerService;

import jsp.customer_service.exception.CustomerNotFoundException;
import jsp.customer_service.exception.DuplicateCustomerException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerResponse registerCustomer(CustomerRequest request) {

        if (customerRepository.existsByEmail(request.getEmail())) {
        	throw new DuplicateCustomerException(
        		    "Customer email already exists"
        		);
        }

        Customer customer = customerMapper.toEntity(request);

        Customer savedCustomer = customerRepository.save(customer);

        return customerMapper.toResponse(savedCustomer);
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {

        Customer customer = customerRepository.findById(id)
        		.orElseThrow(() -> new CustomerNotFoundException(
        			    "Customer not found with ID: " + id
        			));

        return customerMapper.toResponse(customer);
    }

    @Override
    public List<CustomerResponse> getAllCustomers() {

        return customerRepository.findAll()
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }
    
    @Override
    public Page<CustomerResponse> getAllCustomersPaginated(Pageable pageable) {

        return customerRepository.findAll(pageable)
                .map(customerMapper::toResponse);
    }

    @Override
    public CustomerResponse updateCustomer(Long id, CustomerRequest request) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(
        			    "Customer not found with ID: " + id
        			));

        if (!customer.getEmail().equals(request.getEmail())
                && customerRepository.existsByEmail(request.getEmail())) {
            throw  new DuplicateCustomerException(
            	    "Email is already used by another customer"
            		);
        }

        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());

        Customer updatedCustomer = customerRepository.save(customer);

        return customerMapper.toResponse(updatedCustomer);
    }
    
    @Override
    public List<CustomerResponse> searchCustomersByName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Search name cannot be empty");
        }

        return customerRepository
                .findByNameContainingIgnoreCase(name.trim())
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }
    
    @Override
    public Page<CustomerResponse> searchCustomersByNamePaginated(
            String name, Pageable pageable) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Search name cannot be empty");
        }

        return customerRepository
                .findByNameContainingIgnoreCase(name.trim(), pageable)
                .map(customerMapper::toResponse);
    }
    
    @Override
    public List<CustomerResponse> searchCustomersByEmail(String email) {

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email search cannot be empty");
        }

        return customerRepository
                .findByEmailContainingIgnoreCase(email.trim())
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    @Override
    public List<CustomerResponse> searchCustomersByPhone(String phone) {

        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Phone search cannot be empty");
        }

        return customerRepository
                .findByPhoneContaining(phone.trim())
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteCustomer(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with ID: " + id));

        customerRepository.delete(customer);
    }
}