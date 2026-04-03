package heitor_ferreira_evangelista_modanes.e_commerce.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
@Table(name = "Produto")
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    private String nome;
    private double preco;
    private String descricao;
    private String imagem;
    private int estoque;
}
