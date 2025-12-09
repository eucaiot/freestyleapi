package br.com.caio.freestyleapi.repository;

import br.com.caio.freestyleapi.domain.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    CartItem findByCart_IdAndId(Long cartId, Long id);
}

