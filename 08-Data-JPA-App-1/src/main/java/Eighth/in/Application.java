package Eighth.in;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import org.hibernate.internal.build.AllowSysOut;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import Eighth.in.Entity.Product;
import Eighth.in.Entity.Student;
import Eighth.in.Repository.ProductRepository;
import Eighth.in.Repository.StudentRepository;
import jakarta.persistence.Entity;

@SpringBootApplication
public class Application 
{
	public static void main(String[] args) 
		{
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		ProductRepository productrepo = context.getBean(ProductRepository.class);
		
		Product p = new Product(); 
		//p.setProductId(101);
		p.setProductName("Samsung");
		p.setProductPrice(35000);
		productrepo.save(p);
		
		System.out.println("Record inserted.....");
		
		}

	

}
