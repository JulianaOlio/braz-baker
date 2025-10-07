package br.com.brazBaker.api.padeiro;

import br.com.brazBaker.api.endereco.Endereco;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Table(name = "padeiros")
@Entity
public class Padeiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String telefone;

    @Enumerated(EnumType.STRING)
    private Especialidade especialidade;

    @Embedded
    private Endereco endereco;

    private Boolean ativo;

    public Padeiro(DadosCadastroPadeiro dados) {
        this.ativo = true;
        this.nome = dados.nome();
        this.email = dados.email();
        this.telefone = dados.telefone();
        this.especialidade = dados.especialidade();
        this.endereco = new Endereco(dados.endereco());
    }

    public void atualizarInformacoes(@Valid DadosAtualizacaoPadeiro dadosAtualizacaoPadeiro) {
        if (dadosAtualizacaoPadeiro.nome() != null) {
            this.nome = dadosAtualizacaoPadeiro.nome();
        }
        if (dadosAtualizacaoPadeiro.email() != null){
            this.email = dadosAtualizacaoPadeiro.email();
        }
        if (dadosAtualizacaoPadeiro.telefone() != null) {
            this.telefone = dadosAtualizacaoPadeiro.telefone();
        }
        if (dadosAtualizacaoPadeiro.endereco() != null) {
            this.endereco.atualizarEndereco(dadosAtualizacaoPadeiro.endereco());
        }
    }

    public void excluir() {
        this.ativo = false;
    }
}
