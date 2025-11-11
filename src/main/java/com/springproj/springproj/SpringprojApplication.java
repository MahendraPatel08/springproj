package com.springproj.springproj;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringprojApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SpringprojApplication.class, args);
		ProductService productService = context.getBean(ProductService.class);
		// ProductService productService = new ProductService();

		// List<Product> products = productService.getAllProducts();
		// for (Product product : products) {
		// System.out.println(product);
		// }

		Product product = productService.getProduct("Black Apple MAC");
		System.out.println("Retrieved Product: " + product);

		// List<Product> products = productService.getAllPlaceProducts("Black Table");
		// System.out.println("Products : " + products);

		// List<Product> notWarrantyProducts =
		// productService.getAllNotWarrantyProducts(2023);
		// System.out.println("Not Warranty Products : " + notWarrantyProducts);

		// List<Product> containsProducts =
		// productService.getAllProductsContainsText("black");
		// System.out.println("Contains Prods : " + containsProducts);
	}

}
