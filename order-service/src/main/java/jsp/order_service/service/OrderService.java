
package jsp.order_service.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jsp.order_service.exception.OrderNotFoundException;
import jsp.order_service.exception.CustomerNotFoundException;
import jsp.order_service.exception.InvalidOrderException;

import jsp.order_service.client.CustomerClient;
import jsp.order_service.dto.request.OrderItemRequest;
import jsp.order_service.dto.request.OrderRequest;
import jsp.order_service.dto.response.OrderResponse;
import jsp.order_service.entity.Order;
import jsp.order_service.entity.OrderItem;
import jsp.order_service.enums.OrderStatus;
import jsp.order_service.mapper.OrderMapper;
import jsp.order_service.repository.OrderRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerClient customerClient;
    private final OrderMapper orderMapper;

    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {

        // 1. Verify that the customer exists
    	try {
    	    customerClient.getCustomerById(request.getCustomerId());
    	} catch (FeignException.NotFound ex) {
    	    throw new CustomerNotFoundException(
    	            "Customer not found with ID: " + request.getCustomerId()
    	    );
    	}

        // 2. Convert request DTO into Order entity
        Order order = orderMapper.toEntity(request);

        // 3. Calculate item subtotals and attach items to order
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (OrderItemRequest itemRequest : request.getItems()) {

            OrderItem item = orderMapper.toEntity(itemRequest);

            BigDecimal subTotal = itemRequest.getPrice()
                    .multiply(BigDecimal.valueOf(itemRequest.getQuantity()));

            item.setSubTotal(subTotal);

            order.addItem(item);

            totalAmount = totalAmount.add(subTotal);
        }

        // 4. Set order details
        order.setTotalAmount(totalAmount);
        order.setOrderStatus(OrderStatus.PLACED);

        // 5. Save order
        Order savedOrder = orderRepository.save(order);

        // 6. Convert saved entity into response DTO
        return orderMapper.toResponse(savedOrder);
    }
    

    	// Get all orders
		 public List<OrderResponse> getAllOrders() {
		
		     return orderRepository.findAll()
		             .stream()
		             .map(orderMapper::toResponse)
		             .toList();
		 }
		 
		 public Page<OrderResponse> getAllOrdersPaginated(Pageable pageable) {

			    return orderRepository.findAll(pageable)
			            .map(orderMapper::toResponse);
		}
		
		 // Get order by ID
		 public OrderResponse getOrderById(Long id) {
		
			 Order order = orderRepository.findById(id)
				        .orElseThrow(() -> new OrderNotFoundException(
				                "Order not found with ID: " + id
				        ));
		
		     return orderMapper.toResponse(order);
		 }
		 

		public List<OrderResponse> getOrdersByCustomerId(Long customerId) {
		
		    // Verify customer exists through Customer Service
			try {
			    customerClient.getCustomerById(customerId);
			} catch (FeignException.NotFound ex) {
			    throw new CustomerNotFoundException(
			            "Customer not found with ID: " + customerId
			    );
			}
		
		    // Fetch all orders belonging to this customer
		    return orderRepository.findByCustomerId(customerId)
		            .stream()
		            .map(orderMapper::toResponse)
		            .toList();
		}
		
		public Page<OrderResponse> getOrdersByCustomerIdPaginated(
		        Long customerId, Pageable pageable) {

		    // Verify customer exists through Customer Service
		    try {
		        customerClient.getCustomerById(customerId);
		    } catch (FeignException.NotFound ex) {
		        throw new CustomerNotFoundException(
		                "Customer not found with ID: " + customerId
		        );
		    }

		    return orderRepository.findByCustomerId(customerId, pageable)
		            .map(orderMapper::toResponse);
		}
		
		// Get orders by status
		public List<OrderResponse> getOrdersByStatus(OrderStatus orderStatus) {

		    return orderRepository.findByOrderStatus(orderStatus)
		            .stream()
		            .map(orderMapper::toResponse)
		            .toList();
		}

		public OrderResponse updateOrderStatus(
		        Long orderId, OrderStatus newStatus) {
		
			Order order = orderRepository.findById(orderId)
			        .orElseThrow(() -> new OrderNotFoundException(
			                "Order not found with ID: " + orderId
			        ));
			
		    // Prevent changing an already cancelled order
			if (order.getOrderStatus() == OrderStatus.CANCELLED) {
			    throw new InvalidOrderException(
			            "Cancelled orders cannot be updated"
			    );
			}

			// Prevent changing a delivered order
			if (order.getOrderStatus() == OrderStatus.DELIVERED) {
			    throw new InvalidOrderException(
			            "Delivered orders cannot be updated"
			    );
			}
		
		    order.setOrderStatus(newStatus);
		
		    Order updatedOrder = orderRepository.save(order);
		
		    return orderMapper.toResponse(updatedOrder);
		}
		
		public Page<OrderResponse> getOrdersByStatusPaginated(
		        OrderStatus orderStatus, Pageable pageable) {

		    return orderRepository.findByOrderStatus(orderStatus, pageable)
		            .map(orderMapper::toResponse);
		}
		
		public List<OrderResponse> getOrdersByDateRange(
		        LocalDateTime startDate,
		        LocalDateTime endDate) {

		    if (startDate.isAfter(endDate)) {
		        throw new InvalidOrderException(
		                "Start date cannot be after end date");
		    }

		    return orderRepository
		            .findByOrderDateBetween(startDate, endDate)
		            .stream()
		            .map(orderMapper::toResponse)
		            .toList();
		}
		
		public Page<OrderResponse> getOrdersByDateRangePaginated(
		        LocalDateTime startDate,
		        LocalDateTime endDate,
		        Pageable pageable) {

		    if (startDate.isAfter(endDate)) {
		        throw new InvalidOrderException(
		                "Start date cannot be after end date");
		    }

		    return orderRepository
		            .findByOrderDateBetween(startDate, endDate, pageable)
		            .map(orderMapper::toResponse);
		}
		
		public OrderResponse cancelOrder(Long orderId) {

			Order order = orderRepository.findById(orderId)
			        .orElseThrow(() -> new OrderNotFoundException(
			                "Order not found with ID: " + orderId
			        ));

			if (order.getOrderStatus() == OrderStatus.CANCELLED) {
			    throw new InvalidOrderException(
			            "Order is already cancelled"
			    );
			}

			if (order.getOrderStatus() == OrderStatus.DELIVERED) {
			    throw new InvalidOrderException(
			            "Delivered orders cannot be cancelled"
			    );
			}
			
		    order.setOrderStatus(OrderStatus.CANCELLED);

		    Order cancelledOrder = orderRepository.save(order);

		    return orderMapper.toResponse(cancelledOrder);
		}

}
