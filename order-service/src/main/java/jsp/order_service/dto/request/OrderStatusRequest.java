
package jsp.order_service.dto.request;

import jakarta.validation.constraints.NotNull;

import jsp.order_service.enums.OrderStatus;
import lombok.Data;

@Data
public class OrderStatusRequest {

    @NotNull
    private OrderStatus orderStatus;
}
