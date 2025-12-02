package Tenth.in;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import Tenth.in.Entity.Product;
import Tenth.in.Repository.ProductRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
	ConfigurableApplicationContext context	= SpringApplication.run(Application.class, args);
	ProductRepository productRepo = context.getBean(ProductRepository.class);
	List<Product> products = productRepo.getAllProducts();
	products.forEach(System.out::println);
	
	}

}
