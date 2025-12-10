package pe.edu.idat.techsol.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.idat.techsol.entity.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
