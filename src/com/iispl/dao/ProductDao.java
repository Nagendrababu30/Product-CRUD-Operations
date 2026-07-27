package com.iispl.dao;

import java.util.List;

import com.iispl.model.Product;

public interface ProductDao {
	
	public List<Product> listAllProducts();

	public boolean saveProduct(Product product);

	public Product getProduct(String productCode);

	public boolean deleteProduct(String productCode);
	
}
