package heitor_ferreira_evangelista_modanes.e_commerce.repository;

import heitor_ferreira_evangelista_modanes.e_commerce.entity.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EnderecoRepository extends JpaRepository<Endereco, UUID> {
}
