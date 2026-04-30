package com.prowings.orderpreview.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prowings.orderpreview.model.OrderItemsRequest;
import com.prowings.orderpreview.model.OrderLine;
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

        // Apply a discount if total exceeds a certain amount
        if (total > 50000) {
            discount = total * 0.10; // 10% discount
        }

        double finalPrice = total - discount;

        // 🔥 Build response
        
        OrderLine orderLine = new OrderLine();
        orderLine.setProductId(productId);
        orderLine.setProductName(product.getName());
        orderLine.setUnitPrice(product.getPrice());
        orderLine.setQuantity(quantity);
        
        OrderPreview preview = new OrderPreview();
//        preview.setProductId(productId);
//        preview.setProductName(product.getName());
//        preview.setUnitPrice(product.getPrice());
//        preview.setQuantity(quantity);
        preview.setItems(List.of(orderLine));
        preview.setTotalAmount(total);
        preview.setTotalDiscount(discount);
        preview.setFinalAmount(finalPrice);
        preview.setMessage("Order preview generated successfully");

        return preview;
    }


	public OrderPreview generatePreviewForBulkProducts(List<OrderItemsRequest> itemsRequest) {
		
        List<OrderLine> orderLines = new ArrayList<>();

        double totalAmount = 0;
        double totalDiscount = 0;
        
        for(OrderItemsRequest req : itemsRequest)
        {
            // 🔥 Call Product API
            Product product = productClientService.getProduct(req.getProductId());

            double lineTotal = product.getPrice().multiply(new BigDecimal(req.getQuantity())).doubleValue();

            double discount = 0;

            // 🔥 Business rule
            if (lineTotal > 50000) {
                discount = lineTotal * 0.10;
            }

            double finalPrice = lineTotal - discount;

            // 🔥 Build line item
            OrderLine line = new OrderLine();
            line.setProductId(product.getId());
            line.setProductName(product.getName());
            line.setUnitPrice(product.getPrice());
            line.setQuantity(req.getQuantity());
            line.setLineTotal(lineTotal);
            line.setDiscount(discount);
            line.setFinalPrice(finalPrice);

            orderLines.add(line);

            totalAmount += lineTotal;
            totalDiscount += discount;
        }
        
        // 🔥 Final aggregation
        OrderPreview preview = new OrderPreview();
        preview.setItems(orderLines);
        preview.setTotalAmount(totalAmount);
        preview.setTotalDiscount(totalDiscount);
        preview.setFinalAmount(totalAmount - totalDiscount);

        return preview;
	}
}
