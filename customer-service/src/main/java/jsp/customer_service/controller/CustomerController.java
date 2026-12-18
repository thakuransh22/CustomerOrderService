package jsp.customer_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.customer_service.dto.request.CustomerRequest;
import jsp.customer_service.dto.response.CustomerResponse;
import jsp.customer_service.service.CustomerService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/register")
    public ResponseEntity<CustomerResponse> registerCustomer(
            @Valid @RequestBody CustomerRequest request) {

        CustomerResponse response = customerService.registerCustomer(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(
            @PathVariable Long id) {

        return ResponseEntity.ok(customerService.getCustomerById(id));
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponse>> getAllCustomers() {

        return ResponseEntity.ok(customerService.getAllCustomers());
    }
    

	@GetMapping("/page")
	public ResponseEntity<Page<CustomerResponse>> getAllCustomersPaginated(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size,
	        @RequestParam(defaultValue = "id") String sortBy,
	        @RequestParam(defaultValue = "asc") String direction) {
	
	    if (page < 0) {
	        throw new IllegalArgumentException("Page number cannot be negative");
	    }
	
	    if (size < 1 || size > 100) {
	        throw new IllegalArgumentException("Page size must be between 1 and 100");
	    }
	
	    if (!List.of("id", "name", "email").contains(sortBy)) {
	        throw new IllegalArgumentException("Invalid sorting field");
	    }
	
	    Sort.Direction sortDirection;
	
	    try {
	        sortDirection = Sort.Direction.fromString(direction);
	    } catch (IllegalArgumentException ex) {
	        throw new IllegalArgumentException(
	                "Direction must be either asc or desc");
	    }
	
	    Pageable pageable = PageRequest.of(
	            page,
	            size,
	            Sort.by(sortDirection, sortBy)
	    );
	
	    return ResponseEntity.ok(
	            customerService.getAllCustomersPaginated(pageable)
	    );
	}
	
	@GetMapping("/search/page")
	public ResponseEntity<Page<CustomerResponse>> searchCustomersPaginated(
	        @RequestParam String name,
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size,
	        @RequestParam(defaultValue = "name") String sortBy,
	        @RequestParam(defaultValue = "asc") String direction) {

	    if (page < 0)
	        throw new IllegalArgumentException("Page cannot be negative");

	    if (size < 1 || size > 100)
	        throw new IllegalArgumentException("Size must be between 1 and 100");

	    if (!List.of("id", "name", "email").contains(sortBy))
	        throw new IllegalArgumentException("Invalid sorting field");

	    Sort.Direction sortDirection = Sort.Direction.fromString(direction);

	    Pageable pageable = PageRequest.of(
	            page, size, Sort.by(sortDirection, sortBy));

	    return ResponseEntity.ok(
	            customerService.searchCustomersByNamePaginated(name, pageable));
	}


	@GetMapping("/search/email")
	public ResponseEntity<List<CustomerResponse>> searchByEmail(
	        @RequestParam String email) {

	    return ResponseEntity.ok(
	            customerService.searchCustomersByEmail(email));
	}

	@GetMapping("/search/phone")
	public ResponseEntity<List<CustomerResponse>> searchByPhone(
	        @RequestParam String phone) {

	    return ResponseEntity.ok(
	            customerService.searchCustomersByPhone(phone));
	}
	
    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> updateCustomer(
            @PathVariable Long id,
            @Valid @RequestBody CustomerRequest request) {

        return ResponseEntity.ok(customerService.updateCustomer(id, request));
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<CustomerResponse>> searchCustomers(
            @RequestParam String name) {

        return ResponseEntity.ok(
                customerService.searchCustomersByName(name));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long id) {

        customerService.deleteCustomer(id);

        return ResponseEntity.ok("Customer deleted successfully");
    }
}