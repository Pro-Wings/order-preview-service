package com.prowings.orderpreview.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.prowings.orderpreview.model.Product;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductClientService {

	@Autowired
	private RestTemplate restTemplate;

	private final static String BASE_URL = "http://localhost:8084/product-management-service";

	// =========================================
	// 🔥 GET PRODUCT BY ID
	// =========================================
	public Product getProduct(Long id) {

		log.info("inside getProduct method!!!");

		String url = BASE_URL + "/products/"+id;

		log.info("Url for calling product by id : {}", url);
		try {
			ResponseEntity<Product> response = restTemplate.getForEntity(url, Product.class);
			log.info("product of id : {} - fetched succssfully!!!", id);
			log.info("Response status : {}", response.getStatusCode());
			log.info("Response Body : {}", response.getBody());
			return response.getBody();
		} catch (Exception e) {
			log.error("Error while calling get product by id endpoint.. {}", e.getMessage());
			e.printStackTrace();
			return null;
		}

	}

	// =========================================
	// 🔥 GET ALL PRODUCTS (PAGINATION)
	// =========================================
	public List<Product> getAll(int page, int size) {

		String url = BASE_URL + "/products?page={page}&size={size}";

		ResponseEntity<List<Product>> response = restTemplate.exchange(url, HttpMethod.GET,
				new HttpEntity<>(createHeaders()), new ParameterizedTypeReference<List<Product>>() {
				}, page, size);

		return response.getBody();
	}

	private Object createHeaders() {
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		return headers;
	}

	// =========================================
	// 🔥 CREATE PRODUCT
	// =========================================
	public Product create(Product product) {

		String url = BASE_URL + "/products";

		HttpEntity<Product> request = new HttpEntity(product, (MultiValueMap) createHeaders());

		ResponseEntity<Product> response = restTemplate.exchange(url, HttpMethod.POST, request, Product.class);

		return response.getBody();
	}

	// =========================================
	// 🔥 UPDATE PRODUCT
	// =========================================
	public Product update(Long id, Product product) {

		String url = BASE_URL + "/products/{id}";

		HttpEntity<Product> request = new HttpEntity(product, (MultiValueMap) createHeaders());

		ResponseEntity<Product> response = restTemplate.exchange(url, HttpMethod.PUT, request, Product.class, id);

		return response.getBody();
	}

	// =========================================
	// 🔥 DELETE PRODUCT
	// =========================================
	public void delete(Long id) {

		String url = BASE_URL + "/products/{id}";

		restTemplate.exchange(url, HttpMethod.DELETE, new HttpEntity<>(createHeaders()), Void.class, id);
	}

	// =========================================
	// 🔥 SEARCH PRODUCTS
	// =========================================
	public List<Product> search(String name, String category, int page, int size, String sortBy, String sortDir) {

		String url = BASE_URL + "/products/search?name={name}&category={category}"
				+ "&page={page}&size={size}&sortBy={sortBy}&sortDir={sortDir}";

		ResponseEntity<List<Product>> response = restTemplate.exchange(url, HttpMethod.GET,
				new HttpEntity<>(createHeaders()), new ParameterizedTypeReference<List<Product>>() {
				}, name, category, page, size, sortBy, sortDir);

		return response.getBody();
	}

}
