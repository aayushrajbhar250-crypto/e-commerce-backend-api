package e_commerce_platform.service;

import e_commerce_platform.dto.CartDto;
import e_commerce_platform.dto.CartItemDto;
import e_commerce_platform.dto.ProductDto;
import e_commerce_platform.dto.UserCartDto;
import e_commerce_platform.entity.Cart;
import e_commerce_platform.entity.CartItem;
import e_commerce_platform.entity.Product;
import e_commerce_platform.repository.CartItemRepository;
import e_commerce_platform.repository.CartRepository;
import e_commerce_platform.repository.ProductRepository;
import e_commerce_platform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private CartItemRepository cartItemRepo;

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private UserRepository userRepo;

    public CartDto addToCart(Long userId, Long productId) {
        Cart cart = cartRepo.findByUserId(userId);
        if (cart == null) {
            cart = new Cart();
            cart.setUser(userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found")));
            cartRepo.save(cart);
        }

        Product product = productRepo.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));

        // Check if product already exists in cart
        CartItem existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + 1);
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(1);
            cart.getItems().add(newItem);
        }

        return convertToDTO (cartRepo.save(cart));
    }

    public CartDto removeFromCart(Long userId, Long productId) {
        Cart cart = cartRepo.findByUserId(userId);
        if (cart == null) throw new RuntimeException("Cart not found");

        CartItem cartItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst()
                .orElse(null);

        if (cartItem != null) {
            cart.getItems().remove(cartItem);
            cartItemRepo.delete(cartItem);
        }

        return convertToDTO(cartRepo.save(cart));
    }

    public CartDto getCart(Long userId) {
        return convertToDTO(cartRepo.findByUserId(userId));
    }

    // Convert Cart Entity to DTO
    private CartDto convertToDTO(Cart cart) {
        if (cart == null) return null;

        CartDto dto = new CartDto ();
        dto.setId(cart.getId());
        dto.setUser(new UserCartDto (cart.getUser().getId(), cart.getUser().getName()));

        List<CartItemDto> itemDTOs = cart.getItems().stream()
                .map(item -> new CartItemDto (item.getId(),
                        new ProductDto (item.getProduct().getId(), item.getProduct().getName(), item.getProduct().getPrice()),
                        item.getQuantity()))
                .collect( Collectors.toList());

        dto.setItems(itemDTOs);
        return dto;
    }
}
