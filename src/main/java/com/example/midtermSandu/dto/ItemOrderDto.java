package com.example.midtermSandu.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ItemOrderDto {
    public Long id;
    public Long orderId;
    public Long itemId;
    public Integer quantity;
    public BigDecimal totalPrice;
}
