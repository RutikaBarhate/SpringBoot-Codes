package Eighth.in.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

import Eighth.in.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>
{
	
}
