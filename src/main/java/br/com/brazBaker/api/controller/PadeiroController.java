package br.com.brazBaker.api.controller;

import br.com.brazBaker.api.padeiro.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/padeiros")
public class PadeiroController {

    private final PadeiroRepository padeiroRepository;

    public PadeiroController(PadeiroRepository padeiroRepository) {
        this.padeiroRepository = padeiroRepository;
    }

    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroPadeiro dados) {
        padeiroRepository.save(new Padeiro(dados));
    }

    @GetMapping
    public Page<DadosListagemPadeiro> listar(
            @PageableDefault(size = 10, sort = {"nome"})
            Pageable paginacao
    ) {
        return padeiroRepository.findAllByAtivoTrue(paginacao).map(DadosListagemPadeiro::new);
    }

    @PutMapping
    @Transactional
    public void atualizar(@RequestBody @Valid DadosAtualizacaoPadeiro dadosAtualizacaoPadeiro) {
        var padeiro = padeiroRepository.getReferenceById(dadosAtualizacaoPadeiro.id());
        padeiro.atualizarInformacoes(dadosAtualizacaoPadeiro);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void excluir(@PathVariable Long id) {
        var padeiro = padeiroRepository.getReferenceById(id);
        padeiro.excluir();
    }
}
