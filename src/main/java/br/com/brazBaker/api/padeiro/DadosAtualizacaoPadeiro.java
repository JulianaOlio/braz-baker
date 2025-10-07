package br.com.brazBaker.api.padeiro;

import br.com.brazBaker.api.endereco.DadosEndereco;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoPadeiro(
        @NotNull
        Long id,
        String nome,
        String email,
        String telefone,
        @Valid DadosEndereco endereco
) {
}
