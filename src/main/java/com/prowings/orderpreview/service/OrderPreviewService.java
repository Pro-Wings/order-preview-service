package com.prowings.orderpreview.service;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prowings.orderpreview.model.OrderPreview;
import com.prowings.orderpreview.model.Product;

@Service
public class OrderPreviewService {
	
	@Autowired
	private ProductClientService productClientService;

	
    public OrderPreview generatePreview(Long productId, int quantity) {

        // 🔥 Call external API
        Product product = productClientService.getProduct(productId);

        // 🔥 Business logic
        // Convert the int to a BigDecimal first, then multiply
        double total = product.getPrice().multiply(new BigDecimal(quantity)).doubleValue();

        double discount = 0;

        if (total > 50000) {
            discount = total * 0.10; // 10% discount
        }

        double finalPrice = total - discount;

        // 🔥 Build response
        OrderPreview preview = new OrderPreview();
        preview.setProductId(productId);
        preview.setProductName(product.getName());
        preview.setUnitPrice(product.getPrice());
        preview.setQuantity(quantity);
        preview.setTotalPrice(total);
        preview.setDiscount(discount);
        preview.setFinalPrice(finalPrice);
        preview.setMessage("Order preview generated successfully");

        return preview;
    }
}
