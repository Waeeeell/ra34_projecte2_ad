package ra34.projecte2.adoswa34.service;

import ra34.projecte2.adoswa34.dto.CreateOrderRequest;
import ra34.projecte2.adoswa34.dto.OrderDTO;
import ra34.projecte2.adoswa34.dto.OrderItemDTO;
import ra34.projecte2.adoswa34.dto.OrderItemRequest;
import ra34.projecte2.adoswa34.model.*;
import ra34.projecte2.adoswa34.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository,
            CustomerRepository customerRepository, UserRepository userRepository,
            ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.customerRepository = customerRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Map<String, Object> createOrder(CreateOrderRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + request.getCustomerId()));

        User user = customer.getUser();

        Order order = new Order();
        order.setCustomer(customer);
        order.setUser(user);
        order.setOrderStatus(OrderStatus.PENDING);
        order.setTotalAmount(BigDecimal.ZERO);

        Order savedOrder = orderRepository.save(order);

        Set<OrderItemDTO> itemDTOs = new HashSet<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (OrderItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(
                            () -> new RuntimeException("Product not found with id: " + itemRequest.getProductId()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(savedOrder);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setUnitPrice(product.getPrice());

            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            orderItem.setTotalPrice(itemTotal);

            orderItemRepository.save(orderItem);
            savedOrder.getOrderItems().add(orderItem);

            itemDTOs.add(new OrderItemDTO(orderItem));
            totalAmount = totalAmount.add(itemTotal);
        }

        savedOrder.setTotalAmount(totalAmount);
        orderRepository.save(savedOrder);

        return Map.of(
                "order", new OrderDTO(savedOrder),
                "items", itemDTOs);
    }

    @Transactional
    public OrderDTO processOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));

        if (!order.getOrderStatus().equals(OrderStatus.PENDING)) {
            throw new RuntimeException("Order status must be PENDING to process");
        }

        order.setOrderStatus(OrderStatus.PROCESSED);
        Order updatedOrder = orderRepository.save(order);

        return new OrderDTO(updatedOrder);
    }
}
