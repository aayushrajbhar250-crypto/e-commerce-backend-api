package e_commerce_platform.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderItemDto {

    private Long id;

    private ProductDto product;

    private int quantity;
}
