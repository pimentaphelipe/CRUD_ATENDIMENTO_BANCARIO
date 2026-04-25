package seubanco.banco.service;

import seubanco.banco.Model.Conta;
import seubanco.banco.Repository.ContaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import seubanco.banco.exception.ContaNaoEncontradaException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;


@Service
public class ContaService {

    private static final Logger logger = LoggerFactory.getLogger(ContaService.class);

    @Autowired
    private ContaRepository repository;

    public Conta depositar(Long id, Double valor) {
        logger.info("Iniciando depósito na conta {}: R$ {}", id, valor);
        
        if (valor <= 0) {
            logger.warn("Tentativa de depósito com valor inválido: R$ {}", valor);
            throw new RuntimeException("Valor de depósito deve ser maior que zero");
        }

        
        Conta conta = repository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Conta não encontrada para ID: {}", id);
                    return new ContaNaoEncontradaException(id);
                });

        conta.setSaldo(conta.getSaldo() + valor);
        Conta contaAtualizada = repository.save(conta);
        logger.info("Depósito realizado com sucesso. Novo saldo: R$ {}", contaAtualizada.getSaldo());
        return contaAtualizada;
    }

    public Conta sacar(Long id, Double valor) {
        logger.info("Iniciando saque na conta {}: R$ {}", id, valor);
        
        if (valor <= 0) {
            logger.warn("Tentativa de saque com valor inválido: R$ {}", valor);
            throw new RuntimeException("Valor de saque deve ser maior que zero");
        }
        
        Conta conta = repository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Conta não encontrada para ID: {}", id);
                    return new ContaNaoEncontradaException(id);
                });

        if (conta.getSaldo() < valor) {
            logger.warn("Saldo insuficiente na conta {}. Saldo: R$ {}, Solicitado: R$ {}", 
                        id, conta.getSaldo(), valor);
            throw new RuntimeException("Saldo insuficiente");
        }

        conta.setSaldo(conta.getSaldo() - valor);
        Conta contaAtualizada = repository.save(conta);
        logger.info("Saque realizado com sucesso. Novo saldo: R$ {}", contaAtualizada.getSaldo());
        return contaAtualizada;
    }

    // 🔍 LISTAR
    public List<Conta> listar() {
        logger.info("Listando todas as contas");
        List<Conta> contas = repository.findAll();
        logger.info("Total de contas encontradas: {}", contas.size());
        return contas;
    }

    // 🔎 BUSCAR POR ID
    public Conta buscarPorId(Long id) {
        logger.info("Buscando conta com ID: {}", id);
        return repository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Conta não encontrada com ID: {}", id);
                    return new ContaNaoEncontradaException(id);
                });
    }

    // ➕ POST (CRIAR CONTA)
    public Conta salvar(Conta conta) {
        logger.info("Criando nova conta com tipo: {} e titular: {}", conta.getTipo(), conta.getTitular());
        
        // Validação do titular
        if (conta.getTitular() == null || conta.getTitular().trim().isEmpty()) {
            logger.warn("Tentativa de criar conta sem titular");
            throw new RuntimeException("Titular não pode ser vazio");
        }
        
        // Validação do saldo
        if (conta.getSaldo() < 0) {
            logger.warn("Tentativa de criar conta com saldo negativo: R$ {}", conta.getSaldo());
            throw new RuntimeException("Saldo inicial não pode ser negativo");
        }

        Conta contaSalva = repository.save(conta);
        logger.info("Conta criada com sucesso. ID: {}, Titular: {}, Saldo inicial: R$ {}", 
                    contaSalva.getNumero(), contaSalva.getTitular(), contaSalva.getSaldo());
        return contaSalva;
    }

    // ❌ DELETE (REMOVER CONTA)
    public void deletar(Long id) {
        logger.info("Deletando conta com ID: {}", id);
        
        Conta conta = buscarPorId(id); // garante que existe

        repository.delete(conta);
        logger.info("Conta deletada com sucesso. ID: {}", id);
    }
    public Conta atualizarParcial(Long id, Conta dados) {
        logger.info("Atualizando parcialmente conta ID: {}", id);
        
        Conta conta = repository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Conta não encontrada para atualização parcial: {}", id);
                    return new ContaNaoEncontradaException(id);
                });

        // só atualiza se vier valor
        if (dados.getTitular() != null && !dados.getTitular().trim().isEmpty()) {
            conta.setTitular(dados.getTitular());
            logger.info("Titular atualizado para: {}", dados.getTitular());
        }

        if (dados.getTipo() != null) {
            conta.setTipo(dados.getTipo());
            logger.info("Tipo atualizado para: {}", dados.getTipo());
        }

        Conta contaAtualizada = repository.save(conta);
        logger.info("Conta atualizada parcialmente com sucesso. ID: {}", id);
        return contaAtualizada;
    }
}
