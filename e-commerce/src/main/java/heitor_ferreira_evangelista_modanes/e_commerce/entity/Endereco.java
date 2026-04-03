package heitor_ferreira_evangelista_modanes.e_commerce.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

@Entity
@Table(name = "Endereco")
public class Endereco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @NotBlank
    private String rua;

    @NotBlank
    private String cidade;

    @NotBlank
    private String cep;

    @JoinColumn(name = "cliente_id")
    @ManyToOne
    private Cliente cliente;
}
