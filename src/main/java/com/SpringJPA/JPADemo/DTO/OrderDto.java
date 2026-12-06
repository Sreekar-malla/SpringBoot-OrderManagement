package com.SpringJPA.JPADemo.DTO;

import com.SpringJPA.JPADemo.entities.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@AllArgsConstructor
@Getter
@Setter
public class OrderDto {
    private Long id;
    private String productName;
    private User user;
}
