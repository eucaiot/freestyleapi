package br.com.caio.freestyleapi.repository;

import br.com.caio.freestyleapi.domain.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    Optional<Cart> findByIdAndCustomer_Id(Long id, Long customerId);
}
