package heitor_ferreira_evangelista_modanes.e_commerce.service;

import heitor_ferreira_evangelista_modanes.e_commerce.entity.ItemPedido;
import heitor_ferreira_evangelista_modanes.e_commerce.entity.Pedido;
import heitor_ferreira_evangelista_modanes.e_commerce.entity.Produto;
import heitor_ferreira_evangelista_modanes.e_commerce.entity.Status;
import heitor_ferreira_evangelista_modanes.e_commerce.repository.PedidoRepository;
import heitor_ferreira_evangelista_modanes.e_commerce.repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository, ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public Pedido criarPedido(Pedido pedido) {
        pedido.setData(LocalDateTime.now());
        pedido.setStatus(Status.CRIADO);

        double total = 0;

        for (ItemPedido item : pedido.getItens()) {
            Produto produto = produtoRepository.findById(item.getProduto().getId()).orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            if (produto.getEstoque() < item.getQuantidade()) {
                throw new RuntimeException("Estoque insuficiente para o produto: " + produto.getNome());
            }
            produto.setEstoque(produto.getEstoque() - item.getQuantidade());
            item.setPrecoUnitario(produto.getPreco());
            item.setPedido(pedido);

            total += produto.getPreco() * item.getQuantidade();
        }

        pedido.setTotal(total);
        return pedidoRepository.save(pedido);
    }

    public Pedido atualizarStatus(UUID id, Status novoStatus) {

        Pedido pedido = buscarPorId(id);

        if (pedido.getStatus() == Status.CANCELADO) {
            throw new RuntimeException("Pedido já cancelado");
        }

        if (pedido.getStatus() == Status.CRIADO && novoStatus == Status.PAGO ||
                pedido.getStatus() == Status.PAGO && novoStatus == Status.ENVIADO) {

            pedido.setStatus(novoStatus);
            return pedidoRepository.save(pedido);
        }

        throw new RuntimeException("Transição de status inválida");
    }

    public Pedido buscarPorId(UUID id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }

    public void cancelarPedido(UUID id) {
        Pedido pedido = buscarPorId(id);

        if (pedido.getStatus() != Status.CRIADO) {
            throw new RuntimeException("Apenas pedidos CRIADO podem ser cancelados");
        }

        pedido.setStatus(Status.CANCELADO);
        pedidoRepository.save(pedido);

    }

    public List<Pedido> buscarTodos() {
        return pedidoRepository.findAll();
    }


}
