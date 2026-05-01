package e_commerce_platform.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@AllArgsConstructor
@Getter
@Setter
public class CartItemDto {

    private Long id;

    private ProductDto product;

    private int quantity;
}
