package com.SpringJPA.JPADemo.Controller;

import com.SpringJPA.JPADemo.DTO.CreateOrderDto;
import com.SpringJPA.JPADemo.DTO.OrderDto;
import com.SpringJPA.JPADemo.Service.OrderService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/users/{user_id}/orders")
public class OrderController {
    private final OrderService orderService;
    @PostMapping
    public ResponseEntity<OrderDto> create(@PathVariable Long user_id,@RequestBody CreateOrderDto createOrderDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.create(user_id,createOrderDto));
    }
    @GetMapping
    public ResponseEntity<List<OrderDto>> getAllOrders(){
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getAllOrders());
    }
    @GetMapping("/{order_id}")
    public ResponseEntity<OrderDto> getOrderById(@PathVariable("order_id") Long orderId) {
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getOrderById(orderId));
    }

    @PutMapping("/{order_id}")
    public ResponseEntity<OrderDto> updateOrder(@PathVariable("user_id") Long userId, @PathVariable("order_id") Long orderId, @RequestBody CreateOrderDto updateOrderDto) {
        return ResponseEntity.status(HttpStatus.OK).body(orderService.updateOrder(userId, orderId, updateOrderDto));
    }

    @DeleteMapping("/{order_id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable("user_id") Long userId, @PathVariable("order_id") Long orderId) {
        orderService.deleteOrderById(userId, orderId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
