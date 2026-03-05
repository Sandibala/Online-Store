package com.example.midtermSandu.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDto {
    public Long id;
    public BigDecimal totalAmount;
    public List<ItemOrderDto> itemOrders;
}
