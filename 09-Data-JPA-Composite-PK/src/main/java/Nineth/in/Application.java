package Nineth.in;

import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import Nineth.in.Entity.Account;
import Nineth.in.Entity.AccountPK;
import Nineth.in.Repository.AccountReposetory;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
	ConfigurableApplicationContext context	= SpringApplication.run(Application.class, args);
	
	AccountReposetory accountrepo = context.getBean(AccountReposetory.class);
	
	/*AccountPK pk = new AccountPK();
	pk.setAccId(102);
	pk.setAccType("Current");
	pk.setAccNum(7084782719l);
	
	Account acc = new Account();
	acc.setHolderName("Rutika");
	acc.setBranch("Trimurti Chowk");
	acc.setAccountPk(pk);
	
	accountrepo.save(acc);*/
	
	AccountPK pk = new AccountPK();
	pk.setAccId(102);
	pk.setAccType("Current");
	pk.setAccNum(7084782719l);
	
	Optional<Account> findByID = accountrepo.findById(pk);
	System.out.println(findByID.get());
	
	
	
	}

}
