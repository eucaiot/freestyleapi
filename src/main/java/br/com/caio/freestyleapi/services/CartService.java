package br.com.caio.freestyleapi.services;

import br.com.caio.freestyleapi.domain.Cart;
import br.com.caio.freestyleapi.domain.CartItem;
import br.com.caio.freestyleapi.domain.Customer;
import br.com.caio.freestyleapi.domain.Product;
import br.com.caio.freestyleapi.dtos.cart.AddItemToCartRequest;
import br.com.caio.freestyleapi.exceptions.CartException;
import br.com.caio.freestyleapi.exceptions.CustomerException;
import br.com.caio.freestyleapi.exceptions.ProductException;
import br.com.caio.freestyleapi.repository.CartItemRepository;
import br.com.caio.freestyleapi.repository.CartRepository;
import br.com.caio.freestyleapi.repository.CustomerRepository;
import br.com.caio.freestyleapi.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductService productService;
    private final CustomerService customerService;

    public CartService(CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       ProductService productService,
                       CustomerService customerService) {

        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productService = productService;
        this.customerService = customerService;
    }

    public Cart getCart(Long id) throws CartException {
        return cartRepository.findById(id)
                .orElseThrow(() -> new CartException("Cart not found", HttpStatus.NOT_FOUND.value()));
    }

    public Cart addItemToCart(Long cartId, AddItemToCartRequest addItemToCart) throws CustomerException, ProductException {
        Optional<Cart> cartOptional = Optional.empty();
        if (cartId != null || addItemToCart.customerId() != null) {
            cartOptional = cartRepository.findByIdAndCustomer_Id(cartId, addItemToCart.customerId());
        }

        if (cartOptional.isEmpty()) {
            Customer customer = new Customer();
            if (addItemToCart.customerId() != null) {
                customer = customerService.getCustomer(addItemToCart.customerId());

            }

            // Cria carrinho novo
            cartOptional = Optional.of(new Cart(customer));
            var cartSaved = cartRepository.save(cartOptional.get());
        }

        Product product = productService.getProductById(addItemToCart.productId());

        // Lógica manual de encontrar item no array (em vez de query no banco)
        CartItem existingItem = null;
        if (!cartOptional.get().getItems().isEmpty()) {
            existingItem = cartOptional.get()
                    .getItems()
                    .stream()
                    .filter(item -> item.getProduct().getId().equals(addItemToCart.productId()))
                    .findFirst()
                    .orElse(null);
        }

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + addItemToCart.quantity());
            cartItemRepository.save(existingItem);

        } else {
            CartItem newItem = new CartItem();
            newItem.setProduct(product);
            newItem.setQuantity(addItemToCart.quantity());
            newItem.setCart(cartOptional.get());
            var r = cartItemRepository.save(newItem);
            // Atualiza lista em memória para retorno
            if (!cartOptional.get().getItems().isEmpty()) cartOptional.get().addItem(r);
        }

        return cartOptional.get();
    }

    public void removeItemFromCart(Long cartId, Long cartItemId) throws CartException {
        CartItem cartItem = cartItemRepository.findByCart_IdAndId(cartId, cartItemId);
        if (cartItem == null) {
            throw new CartException("Cart item not found", HttpStatus.NOT_FOUND.value());
        }
        cartItemRepository.delete(cartItem);
    }

    public Cart clearCart(Long id) {
        Cart cart = cartRepository.findById(id).orElse(null);
        if (cart == null) {
            return null;
        }

        cartItemRepository.deleteAll(cart.getItems());
        cart.getItems().clear();

        return cartRepository.save(cart);
    }
}

