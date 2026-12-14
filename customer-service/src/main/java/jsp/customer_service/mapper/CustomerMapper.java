package jsp.customer_service.mapper;

import org.mapstruct.Mapper;

import jsp.customer_service.dto.CustomerRequest;
import jsp.customer_service.dto.CustomerResponse;
import jsp.customer_service.entity.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    Customer toEntity(CustomerRequest request);

    CustomerResponse toResponse(Customer customer);
}