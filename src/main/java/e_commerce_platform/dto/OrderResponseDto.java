package e_commerce_platform.dto;

import e_commerce_platform.enums.OrderStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderResponseDto {

    private Long id;

    private UserOrderDto user;

    private List<OrderItemDto> items;

    private BigDecimal totalPrice;

    private LocalDateTime orderDate;

    private OrderStatus status;

}
