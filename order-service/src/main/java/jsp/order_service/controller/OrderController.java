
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

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import jsp.order_service.dto.response.ApiResponse;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Place a new order
	@PostMapping("/place")
	public ResponseEntity<ApiResponse<OrderResponse>> placeOrder(
	        @Valid @RequestBody OrderRequest request) {
	
	    OrderResponse response = orderService.placeOrder(request);
	
	    ApiResponse<OrderResponse> apiResponse = new ApiResponse<>(
	            true,
	            "Order placed successfully",
	            response,
	            LocalDateTime.now()
	    );
	
	    return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
	}


	 // Get all orders
	@GetMapping
	public ResponseEntity<ApiResponse<List<OrderResponse>>> getAllOrders() {

	    List<OrderResponse> orders = orderService.getAllOrders();

	    ApiResponse<List<OrderResponse>> response = new ApiResponse<>(
	            true,
	            "Orders retrieved successfully",
	            orders,
	            LocalDateTime.now()
	    );

	    return ResponseEntity.ok(response);
	}

	@GetMapping("/page")
	public ResponseEntity<Page<OrderResponse>> getAllOrdersPaginated(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size,
	        @RequestParam(defaultValue = "id") String sortBy,
	        @RequestParam(defaultValue = "asc") String direction) {
	
	    if (page < 0) {
	        throw new IllegalArgumentException("Page number cannot be negative");
	    }
	
	    if (size < 1 || size > 100) {
	        throw new IllegalArgumentException("Page size must be between 1 and 100");
	    }
	
	    if (!List.of("id", "totalAmount", "orderStatus").contains(sortBy)) {
	        throw new IllegalArgumentException("Invalid sorting field");
	    }
	
	    Sort.Direction sortDirection;
	
	    try {
	        sortDirection = Sort.Direction.fromString(direction);
	    } catch (IllegalArgumentException ex) {
	        throw new IllegalArgumentException(
	                "Direction must be either asc or desc");
	    }
	
	    Pageable pageable = PageRequest.of(
	            page, size, Sort.by(sortDirection, sortBy));
	
	    return ResponseEntity.ok(
	            orderService.getAllOrdersPaginated(pageable));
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
	 

	@GetMapping("/customer/{customerId}/page")
	public ResponseEntity<Page<OrderResponse>> getOrdersByCustomerIdPaginated(
	        @PathVariable Long customerId,
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size,
	        @RequestParam(defaultValue = "id") String sortBy,
	        @RequestParam(defaultValue = "asc") String direction) {
	
	    if (page < 0) {
	        throw new IllegalArgumentException("Page number cannot be negative");
	    }
	
	    if (size < 1 || size > 100) {
	        throw new IllegalArgumentException("Page size must be between 1 and 100");
	    }
	
	    if (!List.of("id", "totalAmount", "orderStatus").contains(sortBy)) {
	        throw new IllegalArgumentException("Invalid sorting field");
	    }
	
	    Sort.Direction sortDirection;
	
	    try {
	        sortDirection = Sort.Direction.fromString(direction);
	    } catch (IllegalArgumentException ex) {
	        throw new IllegalArgumentException(
	                "Direction must be either asc or desc");
	    }
	
	    Pageable pageable = PageRequest.of(
	            page, size, Sort.by(sortDirection, sortBy));
	
	    return ResponseEntity.ok(
	            orderService.getOrdersByCustomerIdPaginated(
	                    customerId, pageable));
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
	 
	 @GetMapping("/status/{status}")
	 public ResponseEntity<List<OrderResponse>> getOrdersByStatus(
	         @PathVariable OrderStatus status) {

	     return ResponseEntity.ok(
	             orderService.getOrdersByStatus(status)
	     );
	 }
	 
	 @GetMapping("/status/{status}/page")
	 public ResponseEntity<Page<OrderResponse>> getOrdersByStatusPaginated(
	         @PathVariable OrderStatus status,
	         @RequestParam(defaultValue = "0") int page,
	         @RequestParam(defaultValue = "10") int size,
	         @RequestParam(defaultValue = "id") String sortBy,
	         @RequestParam(defaultValue = "asc") String direction) {

	     if (page < 0)
	         throw new IllegalArgumentException("Page number cannot be negative");

	     if (size < 1 || size > 100)
	         throw new IllegalArgumentException("Page size must be between 1 and 100");

	     if (!List.of("id", "totalAmount", "orderStatus").contains(sortBy))
	         throw new IllegalArgumentException("Invalid sorting field");

	     Sort.Direction sortDirection = Sort.Direction.fromString(direction);

	     Pageable pageable = PageRequest.of(
	             page, size, Sort.by(sortDirection, sortBy));

	     return ResponseEntity.ok(
	             orderService.getOrdersByStatusPaginated(status, pageable));
	 }
	 
	 @GetMapping("/date-range")
	 public ResponseEntity<List<OrderResponse>> getOrdersByDateRange(
	         @RequestParam
	         @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	         LocalDateTime startDate,

	         @RequestParam
	         @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	         LocalDateTime endDate) {

	     return ResponseEntity.ok(
	             orderService.getOrdersByDateRange(startDate, endDate));
	 }
	 
	 @GetMapping("/date-range/page")
	 public ResponseEntity<Page<OrderResponse>> getOrdersByDateRangePaginated(
	         @RequestParam
	         @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	         LocalDateTime startDate,

	         @RequestParam
	         @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	         LocalDateTime endDate,

	         @RequestParam(defaultValue = "0") int page,
	         @RequestParam(defaultValue = "10") int size,
	         @RequestParam(defaultValue = "orderDate") String sortBy,
	         @RequestParam(defaultValue = "desc") String direction) {

	     if (page < 0)
	         throw new IllegalArgumentException("Invalid page number");

	     if (size < 1 || size > 100)
	         throw new IllegalArgumentException("Page size must be between 1 and 100");

	     if (!List.of("id", "orderDate", "totalAmount", "orderStatus").contains(sortBy))
	         throw new IllegalArgumentException("Invalid sorting field");

	     Sort.Direction sortDirection = Sort.Direction.fromString(direction);

	     Pageable pageable = PageRequest.of(
	             page, size, Sort.by(sortDirection, sortBy));

	     return ResponseEntity.ok(
	             orderService.getOrdersByDateRangePaginated(
	                     startDate, endDate, pageable));
	 }
	 
	 @PutMapping("/{orderId}/cancel")
	 public ResponseEntity<OrderResponse> cancelOrder(
	         @PathVariable Long orderId) {

	     return ResponseEntity.ok(
	             orderService.cancelOrder(orderId)
	     );
	 }

}
