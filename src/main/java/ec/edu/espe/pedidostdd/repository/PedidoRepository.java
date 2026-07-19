package ec.edu.espe.pedidostdd.repository;

import ec.edu.espe.pedidostdd.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByEstado(String estado);
}
