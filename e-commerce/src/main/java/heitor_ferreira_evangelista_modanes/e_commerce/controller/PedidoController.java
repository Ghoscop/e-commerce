package heitor_ferreira_evangelista_modanes.e_commerce.controller;

import heitor_ferreira_evangelista_modanes.e_commerce.entity.Pedido;
import heitor_ferreira_evangelista_modanes.e_commerce.entity.Status;
import heitor_ferreira_evangelista_modanes.e_commerce.service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public Pedido criar(@RequestBody Pedido pedido) {
        return service.criarPedido(pedido);
    }

    @GetMapping
    public List<Pedido> listar() {
        return service.buscarTodos();
    }

    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable UUID id) {
        return service.buscarPorId(id);
    }

    @PatchMapping("/{id}")
    public Pedido atualizarPedido(@PathVariable UUID id, @RequestParam Status status) {
        return service.atualizarStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable UUID id) {
        service.cancelarPedido(id);
    }
}
