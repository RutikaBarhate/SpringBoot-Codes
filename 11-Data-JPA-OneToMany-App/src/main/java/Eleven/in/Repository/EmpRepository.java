package Eleven.in.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Eleven.in.Entity.Employee;

public interface EmpRepository extends JpaRepository<Employee, Integer>
{

}
