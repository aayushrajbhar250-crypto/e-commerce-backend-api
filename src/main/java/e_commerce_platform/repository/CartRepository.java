package e_commerce_platform.repository;

import e_commerce_platform.entity.Cart;
import e_commerce_platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);

    Cart findByUserId(Long userId);
}
