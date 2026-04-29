package com.prowings.orderpreview.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
}