package com.iispl.service;

import java.util.List;

import com.iispl.model.Product;

public interface ProductService {

	public List<Product> listAllProducts();
	
	public boolean saveProduct(Product product);
	
	public Product getProduct(String productCode);
	
	public boolean deleteProduct(String productCode);
	
}
