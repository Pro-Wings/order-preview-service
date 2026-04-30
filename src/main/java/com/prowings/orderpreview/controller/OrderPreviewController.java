package com.prowings.orderpreview.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prowings.orderpreview.model.OrderItemsRequest;
import com.prowings.orderpreview.model.OrderPreview;
import com.prowings.orderpreview.service.OrderPreviewService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/order-preview")
@Slf4j
public class OrderPreviewController {

    @Autowired
    private OrderPreviewService service;

    @GetMapping
    public OrderPreview preview(@RequestParam("productId") Long productId, @RequestParam("quantity") int quantity) {

    	log.info("Request received for Order-Preview!!");
    	
        return service.generatePreview(productId, quantity);
    }
    
    
    @PostMapping
	public OrderPreview previewBulkProducts(@RequestBody List<OrderItemsRequest> itemsRequests) {

		log.info("Request received for Bult Products Order-Preview!!");

		return service.generatePreviewForBulkProducts(itemsRequests);
	}
}