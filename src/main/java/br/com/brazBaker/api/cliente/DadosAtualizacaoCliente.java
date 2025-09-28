package br.com.brazBaker.api.cliente;

import br.com.brazBaker.api.endereco.DadosEndereco;
import jakarta.validation.Valid;

public record DadosAtualizacaoCliente(
        Long id,
        String nome,
        String email,
        String telefone,
        @Valid DadosEndereco endereco
) {
}
