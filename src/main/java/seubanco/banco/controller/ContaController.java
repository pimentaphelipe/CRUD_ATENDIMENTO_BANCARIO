package seubanco.banco.controller;

import seubanco.banco.Model.Conta;
import seubanco.banco.service.ContaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/contas")
public class ContaController {

    private static final Logger logger = LoggerFactory.getLogger(ContaController.class);

    @Autowired
    private ContaService service;


    @GetMapping("/{id}")
    public Conta buscarPorId(@PathVariable Long id) {
        logger.info("Requisição GET: buscar conta ID {}", id);
        return service.buscarPorId(id);
    }




    @GetMapping
    public List<Conta> listar() {
        logger.info("Requisição GET: listar todas as contas");
        return service.listar();
    }

    @PostMapping
    public Conta criar(@RequestBody Conta conta) {
        logger.info("Requisição POST: criar nova conta do tipo {} para titular {}", 
                    conta.getTipo(), conta.getTitular());
        return service.salvar(conta);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        logger.info("Requisição DELETE: remover conta ID {}", id);
        service.deletar(id);
    }

    @PutMapping("/{id}/depositar")
    public Conta depositar(@PathVariable Long id, @RequestParam Double valor) {
        logger.info("Requisição PUT: depositar R$ {} na conta ID {}", valor, id);
        return service.depositar(id, valor);
    }
    @PatchMapping("/{id}")
    public Conta atualizarParcial(@PathVariable Long id, @RequestBody Conta dados) {
        return service.atualizarParcial(id, dados);
    }

    @PutMapping("/{id}/sacar")
    public Conta sacar(@PathVariable Long id, @RequestParam Double valor) {
        logger.info("Requisição PUT: sacar R$ {} da conta ID {}", valor, id);
        return service.sacar(id, valor);
    }
}