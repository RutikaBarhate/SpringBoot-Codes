package Twelve.in.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Twelve.in.Entity.Passport;

public interface PassportRepository extends JpaRepository<Passport, Integer>
{

}
