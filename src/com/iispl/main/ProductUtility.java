package com.iispl.main;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.iispl.model.Product;
import com.iispl.service.ProductService;
import com.iispl.service.ProductServiceImpl;

public class ProductUtility {
	
	static ProductService productService = new ProductServiceImpl();

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		char goToMainMenu;
		
		do {
			
			System.out.println("1.Save Product 2.List all products 3.Get Product 4.Delete Product");
			int choice = scanner.nextInt();
			
			switch(choice) {
				
				case 1:
					boolean isSaveProductSuccessfull = saveProduct(new Product("P005", "Vivo V27", "Smart phone", 
							LocalDate.of(2026, 07, 27), LocalDate.now().plusYears(6)));
					
					if(isSaveProductSuccessfull) {
						System.out.println("Save Product Successfull");
					} else {
						System.out.println("Save Product Failed");
					}
					
					break;
				
				case 2:
					listAllProducts();
					break;
					
				case 3:
					Product product = getProduct("P001");
					System.out.println("Product Code" + "        " + "Product Name" + "        " + "Product Description"
							 + "        " + "Activation Date" + "        " + "Expiry Date");
					System.out.println(product.getProductCode() + "        " + product.getProductName()
					 + "        " + product.getProductDescription() + "        " + product.getActivationDate()
					 + "        " + product.getExpiryDate());
					
					break;
					
				case 4:
					boolean isDeleteSuccessfull = deleteProduct("P005");
					
					if(isDeleteSuccessfull) {
						System.out.println("Delete Product Successfull.");
					} else {
						System.out.println("Delete Product failed.");
					}
					
					break;
					
				default:
					System.out.println("Inavild Choice");
			}
			
			System.out.println("Do want to continue(y/n): ");
			goToMainMenu = scanner.next().charAt(0);
			
		} while(goToMainMenu == 'y' || goToMainMenu == 'Y');
		
		scanner.close();
	
	}

	private static void listAllProducts() {
		
		List<Product> productList = productService.listAllProducts();
		System.out.println("Product Code" + "        " + "Product Name" + "        " + "Product Description"
				 + "        " + "Activation Date" + "        " + "Expiry Date");
		productList.forEach(product -> {
			System.out.println(product.getProductCode() + "        " + product.getProductName()
			 + "        " + product.getProductDescription() + "        " + product.getActivationDate()
			 + "        " + product.getExpiryDate());
		});
		
	}
	
	private static boolean saveProduct(Product product) {
		return productService.saveProduct(product);
	}
	
	private static Product getProduct(String productCode) {
		
		return productService.getProduct(productCode);
		
	}
	
	private static boolean deleteProduct(String productCode) {
		return productService.deleteProduct(productCode);
	}
	
}
