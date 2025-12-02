package Eighth.in.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Eighth.in.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>
{

}
