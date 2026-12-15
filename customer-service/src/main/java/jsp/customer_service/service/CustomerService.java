package jsp.customer_service.service;

import java.util.List;

import jsp.customer_service.dto.request.CustomerRequest;
import jsp.customer_service.dto.response.CustomerResponse;

public interface CustomerService {
	
	 CustomerResponse registerCustomer(CustomerRequest request);

	    CustomerResponse getCustomerById(Long id);

	    List<CustomerResponse> getAllCustomers();

	    CustomerResponse updateCustomer(Long id, CustomerRequest request);

	    void deleteCustomer(Long id);
}
