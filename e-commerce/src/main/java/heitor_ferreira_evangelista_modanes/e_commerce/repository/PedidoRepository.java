package heitor_ferreira_evangelista_modanes.e_commerce.repository;

import heitor_ferreira_evangelista_modanes.e_commerce.entity.Pedido;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

@Registered
public interface PedidoRepository extends JpaRepository<Pedido, UUID> {

}
