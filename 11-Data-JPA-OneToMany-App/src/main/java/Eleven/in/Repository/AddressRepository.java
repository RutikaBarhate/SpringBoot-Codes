package Eleven.in.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Eleven.in.Entity.Address;

public interface AddressRepository extends JpaRepository<Address, Integer>
{

}
