package e_commerce_platform.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
public class CartDto {

    private Long id;

    private UserCartDto user;

    private List<CartItemDto> items;
}
