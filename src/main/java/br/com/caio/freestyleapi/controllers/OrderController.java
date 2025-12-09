package br.com.caio.freestyleapi.controllers;

import br.com.caio.freestyleapi.domain.Cart;
import br.com.caio.freestyleapi.domain.Order;
import br.com.caio.freestyleapi.domain.User;
import br.com.caio.freestyleapi.dtos.BaseResponse;
import br.com.caio.freestyleapi.dtos.order.CreateOrderRequest;
import br.com.caio.freestyleapi.dtos.order.OrderResponse;
import br.com.caio.freestyleapi.dtos.PaginationResponse;
import br.com.caio.freestyleapi.exceptions.CartException;
import br.com.caio.freestyleapi.exceptions.CustomerException;
import br.com.caio.freestyleapi.mappers.OrderMapper;
import br.com.caio.freestyleapi.services.OrderService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/createOrder")
    public ResponseEntity<Order> createOrder(@Valid @RequestBody CreateOrderRequest body,
                                             HttpSession session) throws CustomerException, CartException {
        Cart cartSession = (Cart) session.getAttribute("cart");

        var result = orderService.createOrder(body, cartSession.getId());

        return ResponseEntity.ok(result);
    }

    @GetMapping("/listOrders")
    public ResponseEntity<BaseResponse<List<OrderResponse>>> listOrders(
            @RequestParam(defaultValue = "0") @PositiveOrZero int pageNumber,
            @RequestParam(defaultValue = "10") @Positive int pageSize,
            HttpSession session) {

        User User = (User) session.getAttribute("user");
        var result = orderService.listOrders(pageNumber, pageSize, User.getId());

        var dto = OrderMapper.toCreateOrderResponseList(result.getContent());
        var response = new BaseResponse<>(dto, new PaginationResponse(result));
        return ResponseEntity.ok(response);
    }
}
