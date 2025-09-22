package br.com.brazBaker.api.cliente;

public record DadosListagemCliente(
        Long id,
        String nome,
        String email,
        String cpf
) {
    public DadosListagemCliente(Cliente client){
        this(client.getId(), client.getNome(), client.getEmail(), client.getCpf());
    }

}
