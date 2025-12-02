package Eleven.in;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import Eleven.in.Entity.Address;
import Eleven.in.Entity.Employee;
import Eleven.in.Repository.EmpRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		EmpRepository empRepo = context.getBean(EmpRepository.class);
		
		Employee em = new Employee();
		em.setEmployeeName("Rutika");
		em.setEmployeesal(25000);
		
		Address add = new Address();
		add.setCity("Pune");
		add.setCountry("India");
		add.setState("Maharashtra");
		add.setEmp(em);
		
		Address add1 = new Address();
		add1.setCity("Nashik");
		add1.setCountry("India");
		add1.setState("Maharashtra");
		add1.setEmp(em);
		
	List<Address> addrList = Arrays.asList(add,add1);
	em.setAddr(addrList);
	
	//EmpRepository empRepo = context.getBean(EmpRepository.class);
	//empRepo.save(em);
	empRepo.findById(2);
	//empRepo.deleteById(1);
	System.out.println("Record Inserted..");
		
	}

}
