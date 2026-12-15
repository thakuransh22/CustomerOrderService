package jsp.customer_service.mapper;

import org.mapstruct.Mapper;

import jsp.customer_service.dto.request.CustomerRequest;
import jsp.customer_service.dto.response.CustomerResponse;
import jsp.customer_service.entity.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    Customer toEntity(CustomerRequest request);

    CustomerResponse toResponse(Customer customer);
}