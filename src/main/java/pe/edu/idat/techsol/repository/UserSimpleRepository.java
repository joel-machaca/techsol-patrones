package pe.edu.idat.techsol.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.idat.techsol.entity.UserSimple;

import java.util.Optional;

public interface UserSimpleRepository extends JpaRepository<UserSimple,Long> {
    Optional<UserSimple> findByUsername(String username);
}
