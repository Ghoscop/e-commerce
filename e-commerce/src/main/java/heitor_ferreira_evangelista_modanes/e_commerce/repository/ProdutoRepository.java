package heitor_ferreira_evangelista_modanes.e_commerce.repository;

import heitor_ferreira_evangelista_modanes.e_commerce.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, UUID> {
}
