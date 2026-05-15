package ra34.projecte2.adoswa34.mapper;

import ra34.projecte2.adoswa34.dto.OrderItemDTO;
import ra34.projecte2.adoswa34.model.OrderItem;

public class OrderItemMapper {

    public static OrderItemDTO toDTO(OrderItem orderItem) {
        if (orderItem == null)
            return null;
        return new OrderItemDTO(orderItem);
    }

    public static OrderItem toEntity(OrderItemDTO dto) {
        if (dto == null)
            return null;
        OrderItem orderItem = new OrderItem();
        orderItem.setId(dto.getId());
        orderItem.setQuantity(dto.getQuantity());
        orderItem.setUnitPrice(dto.getUnitPrice());
        orderItem.setTotalPrice(dto.getTotalPrice());
        return orderItem;
    }
}
