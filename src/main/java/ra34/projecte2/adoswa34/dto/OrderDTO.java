package ra34.projecte2.adoswa34.dto;

import ra34.projecte2.adoswa34.model.Order;
import java.math.BigDecimal;

public class OrderDTO {
    private Long id;
    private String orderStatus;
    private BigDecimal totalAmount;
    private Long customerId;
    private Long userId;

    public OrderDTO(Order order) {
        this.id = order.getId();
        this.orderStatus = order.getOrderStatus().toString();
        this.totalAmount = order.getTotalAmount();
        this.customerId = order.getCustomer().getId();
        this.userId = order.getUser().getId();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
