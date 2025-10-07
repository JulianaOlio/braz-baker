package br.com.brazBaker.api.controller;

import br.com.brazBaker.api.padeiro.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/padeiros")
public class PadeiroController {

    private final PadeiroRepository padeiroRepository;

    public PadeiroController(PadeiroRepository padeiroRepository) {
        this.padeiroRepository = padeiroRepository;
    }

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroPadeiro dados, UriComponentsBuilder uriBuilder) {
        var padeiro = new Padeiro(dados);
        padeiroRepository.save(padeiro);
        var uri = uriBuilder.path("/padeiros/{id}").buildAndExpand(padeiro.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosDetalhamentoPadeiro(padeiro));
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemPadeiro> > listar(
            @PageableDefault(size = 10, sort = {"nome"})
            Pageable paginacao
    ) {
        var page = padeiroRepository.findAllByAtivoTrue(paginacao).map(DadosListagemPadeiro::new);
        return ResponseEntity.ok(page);
    }

    @PutMapping
    @Transactional
    public ResponseEntity atualizar(@RequestBody @Valid DadosAtualizacaoPadeiro dadosAtualizacaoPadeiro) {
        var padeiro = padeiroRepository.getReferenceById(dadosAtualizacaoPadeiro.id());
        padeiro.atualizarInformacoes(dadosAtualizacaoPadeiro);

        return ResponseEntity.ok(new DadosDetalhamentoPadeiro(padeiro));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity excluir(@PathVariable Long id) {
        var padeiro = padeiroRepository.getReferenceById(id);
        padeiro.excluir();
        return ResponseEntity.noContent().build();
    }
}
