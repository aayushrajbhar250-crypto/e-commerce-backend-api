package e_commerce_platform.service;

import e_commerce_platform.dto.*;
import e_commerce_platform.entity.*;
import e_commerce_platform.enums.OrderStatus;
import e_commerce_platform.repository.CartRepository;
import e_commerce_platform.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private CartRepository cartRepo;

    @Transactional
    public OrderResponseDto placeOrder(Long userId) {
        Cart cart = cartRepo.findByUserId(userId);
        if (cart == null || cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(cart.getUser());

        List<OrderItem> orderItems = cart.getItems().stream().map( cartItem -> {
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setOrder(order);
            return orderItem;
        }).collect( Collectors.toList());

        order.setItems(orderItems);

        // Calculate total price
        BigDecimal total = orderItems.stream()
                .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setTotalPrice(total);
//        order.setStatus( OrderStatus.PENDING);
        order.setOrderDate( LocalDateTime.now());

        // Save order (JPA will cascade save orderItems if mapped properly)
        orderRepo.save(order);

        // Clear the cart after placing an order
        cart.getItems().clear();
        cartRepo.save(cart);

        // Convert Order to OrderResponseDTO
        return convertToDTO(order);
    }

    public List<OrderResponseDto> getUserOrders(Long userId) {
        return orderRepo.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private OrderResponseDto convertToDTO(Order order) {
        UserOrderDto userDTO = new UserOrderDto (order.getUser().getId(), order.getUser().getName());
        List<OrderItemDto> itemsDTO = order.getItems().stream().map( orderItem ->
                new OrderItemDto (orderItem.getId(),
                        new ProductDto (orderItem.getProduct().getId(),
                                orderItem.getProduct().getName(),
                                orderItem.getProduct().getPrice()),
                        orderItem.getQuantity())
        ).collect(Collectors.toList());

        return new OrderResponseDto (
                order.getId(), userDTO, itemsDTO,
                order.getTotalPrice(), order.getOrderDate(), order.getStatus()
        );
    }
}
