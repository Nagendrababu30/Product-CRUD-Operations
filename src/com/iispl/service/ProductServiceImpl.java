package com.iispl.service;

import java.util.List;

import com.iispl.dao.ProductDao;
import com.iispl.dao.ProductDaoImpl;
import com.iispl.model.Product;

public class ProductServiceImpl implements ProductService {

	ProductDao productDao = new ProductDaoImpl();
	
	@Override
	public List<Product> listAllProducts() {
		
		return productDao.listAllProducts();
	}

	@Override
	public boolean saveProduct(Product product) {
		
		return productDao.saveProduct(product);
		
	}

	@Override
	public Product getProduct(String productCode) {
		
		return productDao.getProduct(productCode);
		
	}

	@Override
	public boolean deleteProduct(String productCode) {
		
		return productDao.deleteProduct(productCode);
	}

}
