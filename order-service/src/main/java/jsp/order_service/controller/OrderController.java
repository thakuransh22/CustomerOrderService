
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
	public ResponseEntity<ApiResponse<Page<OrderResponse>>> getAllOrdersPaginated(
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

	    Page<OrderResponse> orders =
	            orderService.getAllOrdersPaginated(pageable);

	    ApiResponse<Page<OrderResponse>> response = new ApiResponse<>(
	            true,
	            "Orders retrieved successfully",
	            orders,
	            LocalDateTime.now()
	    );

	    return ResponseEntity.ok(response);
	}

	
	 // Get order by ID
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<OrderResponse>> getOrderById(
	        @PathVariable Long id) {

	    OrderResponse order = orderService.getOrderById(id);

	    ApiResponse<OrderResponse> response = new ApiResponse<>(
	            true,
	            "Order retrieved successfully",
	            order,
	            LocalDateTime.now()
	    );

	    return ResponseEntity.ok(response);
	}
	 

	@GetMapping("/customer/{customerId}/page")
	public ResponseEntity<ApiResponse<Page<OrderResponse>>> getOrdersByCustomerIdPaginated(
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

	    Page<OrderResponse> orders =
	            orderService.getOrdersByCustomerIdPaginated(customerId, pageable);

	    ApiResponse<Page<OrderResponse>> response = new ApiResponse<>(
	            true,
	            "Customer orders retrieved successfully",
	            orders,
	            LocalDateTime.now()
	    );

	    return ResponseEntity.ok(response);
	}

	 
	@PutMapping("/{orderId}/status")
	public ResponseEntity<ApiResponse<OrderResponse>> updateOrderStatus(
	        @PathVariable Long orderId,
	        @Valid @RequestBody OrderStatusRequest request) {

	    OrderResponse order = orderService.updateOrderStatus(
	            orderId, request.getOrderStatus());

	    ApiResponse<OrderResponse> response = new ApiResponse<>(
	            true,
	            "Order status updated successfully",
	            order,
	            LocalDateTime.now()
	    );

	    return ResponseEntity.ok(response);
	}
	 
	 @GetMapping("/status/{status}")
	 public ResponseEntity<ApiResponse<List<OrderResponse>>> getOrdersByStatus(
	         @PathVariable OrderStatus status) {

	     List<OrderResponse> orders =
	             orderService.getOrdersByStatus(status);

	     ApiResponse<List<OrderResponse>> response = new ApiResponse<>(
	             true,
	             "Orders filtered by status retrieved successfully",
	             orders,
	             LocalDateTime.now()
	     );

	     return ResponseEntity.ok(response);
	 }
	 
	 @GetMapping("/status/{status}/page")
	 public ResponseEntity<ApiResponse<Page<OrderResponse>>> getOrdersByStatusPaginated(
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

	     Page<OrderResponse> orders =
	             orderService.getOrdersByStatusPaginated(status, pageable);

	     ApiResponse<Page<OrderResponse>> response = new ApiResponse<>(
	             true,
	             "Filtered orders retrieved successfully",
	             orders,
	             LocalDateTime.now()
	     );

	     return ResponseEntity.ok(response);
	 }
	 
	 @GetMapping("/date-range")
	 public ResponseEntity<ApiResponse<List<OrderResponse>>> getOrdersByDateRange(
	         @RequestParam
	         @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	         LocalDateTime startDate,

	         @RequestParam
	         @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	         LocalDateTime endDate) {

	     List<OrderResponse> orders =
	             orderService.getOrdersByDateRange(startDate, endDate);

	     ApiResponse<List<OrderResponse>> response = new ApiResponse<>(
	             true,
	             "Orders within date range retrieved successfully",
	             orders,
	             LocalDateTime.now()
	     );

	     return ResponseEntity.ok(response);
	 }
	 
	 @GetMapping("/date-range/page")
	 public ResponseEntity<ApiResponse<Page<OrderResponse>>> getOrdersByDateRangePaginated(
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

	     Page<OrderResponse> orders =
	             orderService.getOrdersByDateRangePaginated(
	                     startDate, endDate, pageable);

	     ApiResponse<Page<OrderResponse>> response = new ApiResponse<>(
	             true,
	             "Paginated date-range orders retrieved successfully",
	             orders,
	             LocalDateTime.now()
	     );

	     return ResponseEntity.ok(response);
	 }
	 
	 @PutMapping("/{orderId}/cancel")
	 public ResponseEntity<ApiResponse<OrderResponse>> cancelOrder(
	         @PathVariable Long orderId) {

	     OrderResponse order = orderService.cancelOrder(orderId);

	     ApiResponse<OrderResponse> response = new ApiResponse<>(
	             true,
	             "Order cancelled successfully",
	             order,
	             LocalDateTime.now()
	     );

	     return ResponseEntity.ok(response);
	 }

}
