package heitor_ferreira_evangelista_modanes.e_commerce.controller;

import heitor_ferreira_evangelista_modanes.e_commerce.entity.Endereco;
import heitor_ferreira_evangelista_modanes.e_commerce.service.EnderecoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/enderecos")
public class EnderecoController {

    private final EnderecoService service;

    public EnderecoController(EnderecoService service) {
        this.service = service;
    }

    @PostMapping("/{clienteId}")
    public Endereco criar(@PathVariable UUID clienteId,
                          @RequestBody Endereco endereco) {
        return service.salvar(clienteId, endereco);
    }

    @GetMapping
    public List<Endereco> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Endereco buscar(@PathVariable UUID id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Endereco atualizar(@PathVariable UUID id,
                              @RequestBody Endereco endereco) {
        return service.atualizar(id, endereco);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable UUID id) {
        service.deletar(id);
    }
}