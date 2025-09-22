package br.com.brazBaker.api.controller;

import br.com.brazBaker.api.padeiro.DadosCadastroPadeiro;
import br.com.brazBaker.api.padeiro.DadosListagemPadeiro;
import br.com.brazBaker.api.padeiro.Padeiro;
import br.com.brazBaker.api.padeiro.PadeiroRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/padeiros")
public class PadeiroController {

    private PadeiroRepository padeiroRepository;

    public PadeiroController(PadeiroRepository padeiroRepository) {
        this.padeiroRepository = padeiroRepository;
    }

    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroPadeiro dados){
        padeiroRepository.save(new Padeiro(dados));
    }

    @GetMapping
    public Page<DadosListagemPadeiro> listar(Pageable paginacao){
        return padeiroRepository.findAll(paginacao).map(DadosListagemPadeiro::new);
    }

}
