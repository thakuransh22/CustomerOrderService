
package jsp.customer_service.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import jsp.customer_service.dto.request.CustomerRequest;
import jsp.customer_service.dto.response.CustomerResponse;

public interface CustomerService {

    CustomerResponse registerCustomer(CustomerRequest request);

    CustomerResponse getCustomerById(Long id);

    List<CustomerResponse> getAllCustomers();

    Page<CustomerResponse> getAllCustomersPaginated(Pageable pageable);

    CustomerResponse updateCustomer(Long id, CustomerRequest request);

    void deleteCustomer(Long id);
    
    List<CustomerResponse> searchCustomersByName(String name);
    
    Page<CustomerResponse> searchCustomersByNamePaginated(
            String name, Pageable pageable);
    
    List<CustomerResponse> searchCustomersByEmail(String email);

    List<CustomerResponse> searchCustomersByPhone(String phone);
}
