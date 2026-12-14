package jsp.order_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.order_service.entity.Order;
import jsp.order_service.enums.OrderStatus;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByCustomerId(Long customerId);

    List<Order> findByCustomerIdAndOrderStatus(
            Long customerId, OrderStatus orderStatus);
}