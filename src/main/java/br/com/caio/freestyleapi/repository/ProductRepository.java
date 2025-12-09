package br.com.caio.freestyleapi.repository;

import br.com.caio.freestyleapi.domain.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findById(Long id);
    Optional<Product> findBySlug(String slug);
    Page<Product> findByNameContainingAndCategories_SlugIn(String name, List<String> slugs, Pageable pageable);
    Page<Product> findByNameContaining(String name, Pageable pageable);
    Page<Product> findByCategories_SlugIn(List<String> slugs, Pageable pageable);
}
