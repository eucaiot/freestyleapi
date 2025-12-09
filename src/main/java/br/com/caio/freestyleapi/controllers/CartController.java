package br.com.caio.freestyleapi.controllers;

import br.com.caio.freestyleapi.domain.Cart;
import br.com.caio.freestyleapi.dtos.cart.AddItemToCartRequest;
import br.com.caio.freestyleapi.dtos.cart.RemoveItemFromCartRequest;
import br.com.caio.freestyleapi.exceptions.CartException;
import br.com.caio.freestyleapi.exceptions.CustomerException;
import br.com.caio.freestyleapi.exceptions.ProductException;
import br.com.caio.freestyleapi.services.CartService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/addItemToCart")
    public ResponseEntity<Cart> addItemToCart(@Valid @RequestBody AddItemToCartRequest body,
                                              HttpSession session) throws CustomerException, ProductException {
        Cart cartSession = (Cart) session.getAttribute("cart");

        Cart cart = cartService.addItemToCart(
                cartSession.getId() != null ? cartSession.getId() : null,
                body
        );

        return ResponseEntity.ok(cart);
    }

    @GetMapping("/getCart")
    public ResponseEntity<Cart> getCart(HttpSession session) throws CartException {
        Cart cart = (Cart) session.getAttribute("cart");
        var result = cartService.getCart(cart.getId());

        return ResponseEntity.ok(result);
    }

    @PostMapping("/removeItemFromCart")
    public ResponseEntity<?> removeItemFromCart(@Valid @RequestBody RemoveItemFromCartRequest body,
                                                HttpSession session) throws CartException {
        Cart cartSession = (Cart) session.getAttribute("cart");
        Long cartItemId = body.cartItemId();

        cartService.removeItemFromCart(cartSession.getId(), cartItemId);

        return ResponseEntity.ok("Item removed from cart");
    }

    @PostMapping("/clearCart")
    public ResponseEntity<Cart> clearCart(HttpSession session) {
        Cart cartSession = (Cart) session.getAttribute("cart");
        var result = cartService.clearCart(cartSession.getId());

        return ResponseEntity.ok(result);
    }
}
