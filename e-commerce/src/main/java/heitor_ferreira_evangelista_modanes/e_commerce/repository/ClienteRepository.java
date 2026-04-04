package heitor_ferreira_evangelista_modanes.e_commerce.repository;

import heitor_ferreira_evangelista_modanes.e_commerce.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, UUID> {

    boolean existsByEmail(String email);
    Optional <Cliente> findByEmail(String email);

}
