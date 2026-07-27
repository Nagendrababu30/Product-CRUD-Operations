package com.iispl.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.iispl.connectionpool.ConnectionPool;
import com.iispl.model.Product;

public class ProductDaoImpl implements ProductDao {

	@Override
	public List<Product> listAllProducts() {
		
		List<Product> productList = new ArrayList<Product>();
		Connection connection = null;
		String selectSQL = "SELECT * FROM product";
		PreparedStatement preparedStatement = null;
		
		try {
			
			DataSource dataSource = ConnectionPool.getDataSource();
			connection = dataSource.getConnection();
			preparedStatement = connection.prepareStatement(selectSQL);
			
			ResultSet resultSet = preparedStatement.executeQuery();
			
			while(resultSet.next()) {
				
				productList.add(new Product(resultSet.getString(1), resultSet.getString(2),
						resultSet.getString(3), resultSet.getDate(4).toLocalDate(), resultSet.getDate(5).toLocalDate()));
				
			}
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
		return productList;
	}

	@Override
	public boolean saveProduct(Product product) {
		
		Connection connection = null;
		String insertSQL = "INSERT INTO product VALUES (?, ?, ?, ?, ?)";
		PreparedStatement preparedStatement = null;
		
		try {
			
			DataSource dataSource = ConnectionPool.getDataSource();
			connection = dataSource.getConnection();
			preparedStatement = connection.prepareStatement(insertSQL);
			
			
			preparedStatement.setString(1, product.getProductCode());
			preparedStatement.setString(2, product.getProductName());
			preparedStatement.setString(3, product.getProductDescription());
			preparedStatement.setObject(4, product.getActivationDate());
			preparedStatement.setObject(5, product.getExpiryDate());
			
			int noOfRowsAffected = preparedStatement.executeUpdate();
			
			if(noOfRowsAffected != 1) {
				return false;
			}
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
		return true;
	}

	@Override
	public Product getProduct(String productCode) {
		
		Connection connection = null;
		String selectSQL = "SELECT * FROM product WHERE product_code = ?";
		PreparedStatement preparedStatement = null;
		Product product = null;
		
		try {
			

			DataSource dataSource = ConnectionPool.getDataSource();
			connection = dataSource.getConnection();
			preparedStatement = connection.prepareStatement(selectSQL);
			
			preparedStatement.setString(1, productCode);
			
			ResultSet resultSet = preparedStatement.executeQuery();
			
			while(resultSet.next()) {
				
				product = new Product(resultSet.getString(1), resultSet.getString(2),
						resultSet.getString(3), resultSet.getDate(4).toLocalDate(), 
						resultSet.getDate(5).toLocalDate());
				
			}
		
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
		return product;
		
	}

	@Override
	public boolean deleteProduct(String productCode) {
		
		Connection connection = null;
		String deleteSQL = "DELETE FROM product WHERE product_code = ?";
		PreparedStatement preparedStatement = null;
		
		try {
			
			DataSource dataSource = ConnectionPool.getDataSource();
			connection = dataSource.getConnection();
			preparedStatement = connection.prepareStatement(deleteSQL);
			
			
			preparedStatement.setString(1, productCode);
			
			
			int noOfRowsAffected = preparedStatement.executeUpdate();
			
			if(noOfRowsAffected <= 0) {
				return false;
			}
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
		return true;
	}

}
