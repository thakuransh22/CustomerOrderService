package jsp.customer_service.service;

import java.util.List;

import jsp.customer_service.dto.CustomerRequest;
import jsp.customer_service.dto.CustomerResponse;

public interface CustomerService {
	
	 CustomerResponse registerCustomer(CustomerRequest request);

	    CustomerResponse getCustomerById(Long id);

	    List<CustomerResponse> getAllCustomers();

	    CustomerResponse updateCustomer(Long id, CustomerRequest request);

	    void deleteCustomer(Long id);
}
