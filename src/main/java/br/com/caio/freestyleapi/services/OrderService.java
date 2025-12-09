package br.com.caio.freestyleapi.services;

import br.com.caio.freestyleapi.domain.*;
import br.com.caio.freestyleapi.dtos.order.CreateOrderRequest;
import br.com.caio.freestyleapi.enums.PaymentMethod;
import br.com.caio.freestyleapi.exceptions.CartException;
import br.com.caio.freestyleapi.exceptions.CustomerException;
import br.com.caio.freestyleapi.repository.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final CartService cartService;
    private final CustomerService customerService;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final PaymentService paymentService;

    public OrderService(CartService cartService,
                        CustomerService customerService,
                        OrderRepository orderRepository,
                        OrderItemRepository orderItemRepository,
                        PaymentService payment) {

        this.cartService = cartService;
        this.customerService = customerService;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.paymentService = payment;
    }


    @Transactional
    public Order createOrder(CreateOrderRequest orderRequest, Long cartId) throws CartException, CustomerException {
        Cart cart = cartService.getCart(cartId);
        Customer customer = customerService.getCustomer(orderRequest.customerId());
        Order newOrder = new Order(customer);

        List<OrderItem> createdOrderItems = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem(newOrder, cartItem.getProduct(), cartItem.getQuantity());
            createdOrderItems.add(orderItemRepository.save(orderItem));
        }

        newOrder.setOrderItems(createdOrderItems);
        newOrder = orderRepository.save(newOrder);

        cartService.clearCart(cartId);
        paymentService.process(newOrder, orderRequest);

        return newOrder;

    }

    public Page<Order> listOrders(int pageNumber, int pageSize, Long customerId) {
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize);
        Page<Order> orderPage;

        if (customerId != null) {
            orderPage = orderRepository.findByCustomer_Id(customerId, pageRequest);
            return orderPage;
        }

        return orderRepository.findAll(pageRequest);
    }
}
