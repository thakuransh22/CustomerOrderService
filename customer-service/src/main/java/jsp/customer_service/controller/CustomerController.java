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

import java.time.LocalDateTime;
import jsp.customer_service.dto.response.ApiResponse;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<CustomerResponse>> registerCustomer(
            @Valid @RequestBody CustomerRequest request) {

        CustomerResponse response = customerService.registerCustomer(request);

        ApiResponse<CustomerResponse> apiResponse = new ApiResponse<>(
                true,
                "Customer registered successfully",
                response,
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerById(
            @PathVariable Long id) {

        CustomerResponse response = customerService.getCustomerById(id);

        ApiResponse<CustomerResponse> apiResponse = new ApiResponse<>(
                true,
                "Customer retrieved successfully",
                response,
                LocalDateTime.now()
        );

        return ResponseEntity.ok(apiResponse);
    }
    
    //Gettig all customer 
    @GetMapping
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> getAllCustomers() {

        List<CustomerResponse> response = customerService.getAllCustomers();

        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Customers retrieved successfully",
                response,
                LocalDateTime.now()
        ));
    }
    

    @GetMapping("/page")
    public ResponseEntity<ApiResponse<Page<CustomerResponse>>> getAllCustomersPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        if (page < 0)
            throw new IllegalArgumentException("Page number cannot be negative");

        if (size < 1 || size > 100)
            throw new IllegalArgumentException("Page size must be between 1 and 100");

        if (!List.of("id", "name", "email").contains(sortBy))
            throw new IllegalArgumentException("Invalid sorting field");

        Sort.Direction sortDirection;

        try {
            sortDirection = Sort.Direction.fromString(direction);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Direction must be either asc or desc");
        }

        Pageable pageable = PageRequest.of(
                page, size, Sort.by(sortDirection, sortBy));

        Page<CustomerResponse> response =
                customerService.getAllCustomersPaginated(pageable);

        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Customers retrieved successfully",
                response,
                LocalDateTime.now()
        ));
    }
	
    @GetMapping("/search/page")
    public ResponseEntity<ApiResponse<Page<CustomerResponse>>> searchCustomersPaginated(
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

        Page<CustomerResponse> response =
                customerService.searchCustomersByNamePaginated(name, pageable);

        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Customer search results retrieved successfully",
                response,
                LocalDateTime.now()
        ));
    }


    @GetMapping("/search/email")
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> searchByEmail(
            @RequestParam String email) {

        List<CustomerResponse> response =
                customerService.searchCustomersByEmail(email);

        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Customer email search completed successfully",
                response,
                LocalDateTime.now()
        ));
    }

    @GetMapping("/search/phone")
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> searchByPhone(
            @RequestParam String phone) {

        List<CustomerResponse> response =
                customerService.searchCustomersByPhone(phone);

        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Customer phone search completed successfully",
                response,
                LocalDateTime.now()
        ));
    }
	
    //Update customer details
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomer(
            @PathVariable Long id,
            @Valid @RequestBody CustomerRequest request) {

        CustomerResponse response = customerService.updateCustomer(id, request);

        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Customer updated successfully",
                response,
                LocalDateTime.now()
        ));
    }
    
    //Search customers by name
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> searchCustomers(
            @RequestParam String name) {

        List<CustomerResponse> response =
                customerService.searchCustomersByName(name);

        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Customer search completed successfully",
                response,
                LocalDateTime.now()
        ));
    }

    //Delete customer by id
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCustomer(
            @PathVariable Long id) {

        customerService.deleteCustomer(id);

        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Customer deleted successfully",
                null,
                LocalDateTime.now()
        ));
    }
}