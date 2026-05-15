package ra34.projecte2.adoswa34.mapper;

import ra34.projecte2.adoswa34.dto.OrderDTO;
import ra34.projecte2.adoswa34.model.Order;

public class OrderMapper {

    public static OrderDTO toDTO(Order order) {
        if (order == null)
            return null;
        return new OrderDTO(order);
    }

    public static Order toEntity(OrderDTO dto) {
        if (dto == null)
            return null;
        Order order = new Order();
        order.setId(dto.getId());
        order.setOrderStatus(ra34.projecte2.adoswa34.model.OrderStatus.valueOf(dto.getOrderStatus()));
        order.setTotalAmount(dto.getTotalAmount());
        return order;
    }
}
