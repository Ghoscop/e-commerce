package heitor_ferreira_evangelista_modanes.e_commerce.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.UUID;


@Entity
@Table (name = "Cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @NotBlank
    @Column
    private String nome;

    @NotBlank
    @Column (unique = true)
    private String email;

    @OneToMany (mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Endereco> enderecos;

    @OneToMany (mappedBy = "cliente")
    private List<Pedido> pedidos;
}
