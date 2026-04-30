package com.prowings.orderpreview.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemsRequest {
	
	private Long productId;
	private int quantity;

}
