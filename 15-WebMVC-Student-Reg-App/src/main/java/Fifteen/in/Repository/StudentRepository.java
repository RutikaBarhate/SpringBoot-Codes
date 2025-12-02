package Fifteen.in.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Fifteen.in.Entity.StudentEntity;
public interface StudentRepository extends JpaRepository<StudentEntity, Integer>
{

}
