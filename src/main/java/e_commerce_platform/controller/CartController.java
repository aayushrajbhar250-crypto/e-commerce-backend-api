package e_commerce_platform.controller;

import e_commerce_platform.dto.CartDto;
import e_commerce_platform.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<CartDto> addToCart(@RequestParam Long userId, @RequestParam Long productId) {
        return ResponseEntity.ok(cartService.addToCart(userId, productId));
    }

    @DeleteMapping("/remove")
    public ResponseEntity<CartDto> removeFromCart(@RequestParam Long userId, @RequestParam Long productId) {
        return ResponseEntity.ok(cartService.removeFromCart(userId, productId));
    }

    @GetMapping
    public ResponseEntity<CartDto> getCart(@RequestParam Long userId) {
        return ResponseEntity.ok(cartService.getCart(userId));
    }
}
