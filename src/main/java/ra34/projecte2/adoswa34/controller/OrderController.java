package ra34.projecte2.adoswa34.controller;

import ra34.projecte2.adoswa34.dto.CreateOrderRequest;
import ra34.projecte2.adoswa34.dto.OrderDTO;
import ra34.projecte2.adoswa34.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createOrder(@RequestBody CreateOrderRequest request) {
        Map<String, Object> response = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{orderId}/process")
    public ResponseEntity<OrderDTO> processOrder(@PathVariable Long orderId) {
        OrderDTO order = orderService.processOrder(orderId);
        return ResponseEntity.ok(order);
    }
}
