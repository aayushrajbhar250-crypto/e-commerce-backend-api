package e_commerce_platform.repository;


import e_commerce_platform.entity.Cart;
import e_commerce_platform.entity.CartItem;
import e_commerce_platform.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    Optional<CartItem> findByCartAndProduct(Cart cart, Product product);
}
