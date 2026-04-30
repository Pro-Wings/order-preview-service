package com.prowings.orderpreview.model;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderLine {
	
    private Long productId;
    private String productName;
    private BigDecimal unitPrice;
    private int quantity;
    private Double lineTotal;
    private Double discount;
    private Double finalPrice;

}
