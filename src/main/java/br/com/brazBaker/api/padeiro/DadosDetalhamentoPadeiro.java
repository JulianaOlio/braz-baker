package br.com.brazBaker.api.padeiro;

import br.com.brazBaker.api.endereco.Endereco;

public record DadosDetalhamentoPadeiro(
        Long id,
        String nome,
        String telefone,
        String email,
        Especialidade especialidade,
        Endereco endereco) {

    public DadosDetalhamentoPadeiro(Padeiro padeiro) {
        this(padeiro.getId(), padeiro.getNome(), padeiro.getTelefone(), padeiro.getEmail(),padeiro.getEspecialidade(),padeiro.getEndereco());
    }
}

