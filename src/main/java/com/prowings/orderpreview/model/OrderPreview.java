package com.prowings.orderpreview.model;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderPreview {
	
    private Long productId;
    private String productName;
    private BigDecimal unitPrice;
    private int quantity;
    private Double totalPrice;
    private Double discount;
    private Double finalPrice;
    private String message;

}
