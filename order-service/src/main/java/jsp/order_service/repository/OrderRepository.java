
package jsp.order_service.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import jsp.order_service.entity.Order;
import jsp.order_service.enums.OrderStatus;

import java.time.LocalDateTime;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByCustomerId(Long customerId);

    Page<Order> findByCustomerId(Long customerId, Pageable pageable);

    List<Order> findByCustomerIdAndOrderStatus(
            Long customerId, OrderStatus orderStatus);
    
    List<Order> findByOrderStatus(OrderStatus orderStatus);
    
    Page<Order> findByOrderStatus(OrderStatus orderStatus, Pageable pageable);
    
    List<Order> findByOrderDateBetween(
            LocalDateTime startDate,
            LocalDateTime endDate
    );
    
    Page<Order> findByOrderDateBetween(
            LocalDateTime startDate,
            LocalDateTime endDate,
            Pageable pageable
    );
}
