package pe.edu.idat.techsol.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.idat.techsol.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
