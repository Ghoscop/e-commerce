package heitor_ferreira_evangelista_modanes.e_commerce.service;

import heitor_ferreira_evangelista_modanes.e_commerce.entity.Cliente;
import heitor_ferreira_evangelista_modanes.e_commerce.entity.Endereco;
import heitor_ferreira_evangelista_modanes.e_commerce.repository.EnderecoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EnderecoService {

    private final EnderecoRepository enderecoRepository;
    private final ClienteService clienteService;

    public EnderecoService(EnderecoRepository enderecoRepository, ClienteService clienteService) {
        this.enderecoRepository = enderecoRepository;
        this.clienteService = clienteService;
    }

    public Endereco salvar(UUID clienteId, Endereco endereco) {
        Cliente cliente = clienteService.buscarPorId(clienteId);

        if (endereco.getRua() == null || endereco.getRua().isBlank()) {
            throw new RuntimeException("Rua é obrigatória");
        }

        if (endereco.getCidade() == null || endereco.getCidade().isBlank()) {
            throw new RuntimeException("Cidade é obrigatória");
        }

        if (endereco.getCep() == null || endereco.getCep().isBlank()) {
            throw new RuntimeException("CEP é obrigatório");
        }

        endereco.setCliente(cliente);

        return enderecoRepository.save(endereco);
    }

    public Endereco buscarPorId(UUID id) {
        return enderecoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Endereço não encontrado"));
    }

    public List<Endereco> listar() {
        return enderecoRepository.findAll();
    }

    public Endereco atualizar(UUID id, Endereco enderecoAtualizado) {
        Endereco endereco = buscarPorId(id);

        endereco.setRua(enderecoAtualizado.getRua());
        endereco.setCidade(enderecoAtualizado.getCidade());
        endereco.setCep(enderecoAtualizado.getCep());

        return enderecoRepository.save(endereco);
    }

    public void deletar(UUID id) {
        Endereco endereco = buscarPorId(id);
        enderecoRepository.delete(endereco);
    }
}