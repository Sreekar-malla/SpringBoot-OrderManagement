package com.SpringJPA.JPADemo.Service;

import com.SpringJPA.JPADemo.DTO.CreateOrderDto;
import com.SpringJPA.JPADemo.DTO.OrderDto;
import com.SpringJPA.JPADemo.Repository.OrderRepository;
import com.SpringJPA.JPADemo.Repository.UserRepository;
import com.SpringJPA.JPADemo.entities.Order;
import com.SpringJPA.JPADemo.entities.User;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    @Transactional
    public  OrderDto create(Long id, CreateOrderDto createOrderDto) {
        User user = userRepository.findById(id).orElseThrow();
        Order order = new Order();
        order.setUser(user);
        order.setProductName(createOrderDto.getProductName());
        Order saved = orderRepository.save(order);
        return new OrderDto(saved.getId(),saved.getProductName(),saved.getUser());
    }

    public List<OrderDto> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        List<OrderDto> orderlist = new ArrayList<>();
        for(Order order : orders){
            OrderDto orderDto = new OrderDto(order.getId(),order.getProductName(),order.getUser());
            orderlist.add(orderDto);
        }
        return orderlist;
    }


    public List<OrderDto> getOrdersByUserId(Long userId) {

        List<Order> orders = orderRepository.findByUserId(userId);
        List<OrderDto> orderList = new ArrayList<>();

        for (Order order : orders) {
            OrderDto orderDto = new OrderDto(order.getId(), order.getProductName(), order.getUser()
            );

            orderList.add(orderDto);
        }

        return orderList;
    }

    public OrderDto getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow();
        return new OrderDto(order.getId(), order.getProductName(), order.getUser());
    }


    @Transactional
    public OrderDto updateOrder(Long userId, Long orderId, CreateOrderDto updateOrderDto) {
        Order order = orderRepository.findByIdAndUserId(orderId, userId).orElseThrow();
        order.setProductName(updateOrderDto.getProductName());
        Order saved = orderRepository.save(order);
        return new OrderDto(
                saved.getId(),
                saved.getProductName(),
                saved.getUser()
        );
    }

    @Transactional
    public void deleteOrderById(Long userId, Long orderId) {
        Order order = orderRepository.findByIdAndUserId(orderId, userId).orElseThrow();
        orderRepository.delete(order);
    }


}
