package Twelve.in;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import Twelve.in.Entity.Passport;
import Twelve.in.Entity.Person;
import Twelve.in.Repository.PassportRepository;
import Twelve.in.Repository.PersonRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		
		PersonRepository personRepo = context.getBean(PersonRepository.class);
		PassportRepository passportRepo = context.getBean(PassportRepository.class);
		
		/*Person p = new Person();
		p.setPersonName("Rutika");
		p.setPersonGender("Female");
		
		Passport ps = new Passport();
		ps.setPassportNum("KV234J");
		ps.setIssuDate(LocalDate.now());
		ps.setExpiryDate(LocalDate.now().plusYears(10));
		
		p.setPassport(ps);
		ps.setPerson(p);
		
		personRepo.save(p);*/
		
		personRepo.findById(1);
	}

}
