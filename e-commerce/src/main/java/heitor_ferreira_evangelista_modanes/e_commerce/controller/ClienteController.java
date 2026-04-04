package heitor_ferreira_evangelista_modanes.e_commerce.controller;

import heitor_ferreira_evangelista_modanes.e_commerce.entity.Cliente;
import heitor_ferreira_evangelista_modanes.e_commerce.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @PostMapping
    public Cliente criarCliente(@RequestBody @Valid Cliente cliente) {
        return service.salvar(cliente);
    }

    @GetMapping
    public List<Cliente> buscarTodos() {
        return service.buscarTodos();
    }

    @GetMapping("/{id}")
    public Cliente buscar(@PathVariable UUID id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/email")
    public Cliente buscarPorEmail(@RequestParam String email) {
        return service.buscarPorEmail(email);
    }

    @PutMapping("/{id}")
    public void atualizar(@PathVariable UUID id, @RequestBody Cliente clienteAtualizado) {
        service.clienteAtualizar(id, clienteAtualizado);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable UUID id) {
        service.deletar(id);
    }
}
