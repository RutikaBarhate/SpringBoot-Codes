package Twelve.in.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Twelve.in.Entity.Person;

public interface PersonRepository extends JpaRepository<Person, Integer>
{

}
