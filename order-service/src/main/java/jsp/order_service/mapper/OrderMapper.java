package jsp.order_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import jsp.order_service.dto.request.OrderItemRequest;
import jsp.order_service.dto.request.OrderRequest;
import jsp.order_service.dto.response.OrderItemResponse;
import jsp.order_service.dto.response.OrderResponse;
import jsp.order_service.entity.Order;
import jsp.order_service.entity.OrderItem;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "order", ignore = true)
    @Mapping(target = "subTotal", ignore = true)
    OrderItem toEntity(OrderItemRequest request);

    OrderItemResponse toResponse(OrderItem item);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "orderStatus", ignore = true)
    @Mapping(target = "orderDate", ignore = true)
    @Mapping(target = "items", ignore = true)
    Order toEntity(OrderRequest request);

    OrderResponse toResponse(Order order);
}