package com.capstone.order.entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    private Long id;
    private Long productId;
    private Long userId;
    private Integer quantity;
}
