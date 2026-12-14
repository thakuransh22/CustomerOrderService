
package jsp.order_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import jsp.order_service.dto.request.OrderRequest;
import jsp.order_service.dto.request.OrderStatusRequest;
import jsp.order_service.dto.response.OrderResponse;
import jsp.order_service.enums.OrderStatus;
import jsp.order_service.service.OrderService;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Place a new order
    @PostMapping("/place")
    public ResponseEntity<OrderResponse> placeOrder(
            @Valid @RequestBody OrderRequest request) {

        OrderResponse response = orderService.placeOrder(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    

	 // Get all orders
	 @GetMapping
	 public ResponseEntity<List<OrderResponse>> getAllOrders() {
	
	     return ResponseEntity.ok(orderService.getAllOrders());
	 }
	
	 // Get order by ID
	 @GetMapping("/{id}")
	 public ResponseEntity<OrderResponse> getOrderById(
	         @PathVariable Long id) {
	
	     return ResponseEntity.ok(orderService.getOrderById(id));
	 }
	 
	 // Get orders by customer ID
	 @GetMapping("/customer/{customerId}")
	 public ResponseEntity<List<OrderResponse>> getOrdersByCustomerId(
	         @PathVariable Long customerId) {

	     return ResponseEntity.ok(
	             orderService.getOrdersByCustomerId(customerId)
	     );
	 }
	 
	 @PutMapping("/{orderId}/status")
	 public ResponseEntity<OrderResponse> updateOrderStatus(
	         @PathVariable Long orderId,
	         @Valid @RequestBody OrderStatusRequest request) {

	     return ResponseEntity.ok(
	             orderService.updateOrderStatus(
	                     orderId, request.getOrderStatus()
	             )
	     );
	 }
	 
	 @PutMapping("/{orderId}/cancel")
	 public ResponseEntity<OrderResponse> cancelOrder(
	         @PathVariable Long orderId) {

	     return ResponseEntity.ok(
	             orderService.cancelOrder(orderId)
	     );
	 }

}
