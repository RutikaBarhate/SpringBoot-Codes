package Nineth.in.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Nineth.in.Entity.Account;
import Nineth.in.Entity.AccountPK;

public interface AccountReposetory extends JpaRepository<Account, AccountPK>
{

}
