package heitor_ferreira_evangelista_modanes.e_commerce.service;

import heitor_ferreira_evangelista_modanes.e_commerce.entity.Produto;
import heitor_ferreira_evangelista_modanes.e_commerce.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto salvar(Produto produto) {
        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new RuntimeException("Nome é obrigatório");
        }

        if (produto.getPreco() <= 0) {
            throw new RuntimeException("Preço deve ser maior que zero");
        }

        if (produto.getEstoque() < 0) {
            throw new RuntimeException("Estoque não pode ser negativo");
        }

        return produtoRepository.save(produto);
    }

    public Produto buscarPorId(UUID id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    public Produto atualizar(UUID id, Produto produtoAtualizado) {
        Produto produto = buscarPorId(id);

        if (produtoAtualizado.getPreco() <= 0) {
            throw new RuntimeException("Preço inválido");
        }

        if (produtoAtualizado.getEstoque() < 0) {
            throw new RuntimeException("Estoque inválido");
        }

        produto.setNome(produtoAtualizado.getNome());
        produto.setPreco(produtoAtualizado.getPreco());
        produto.setEstoque(produtoAtualizado.getEstoque());

        return produtoRepository.save(produto);
    }

    public void deletar(UUID id) {
        Produto produto = buscarPorId(id);
        produtoRepository.delete(produto);
    }
}