package com.prowings.orderpreview.model;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderPreview {
	
	private List<OrderLine> items;
    private Double totalAmount;
    private Double totalDiscount;
    private Double finalAmount;
    private String message;

}
