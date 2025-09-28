package br.com.brazBaker.api.padeiro;

public record DadosListagemPadeiro(
        Long id,
        String nome,
        String email,
        String telefone,
        Especialidade especialidade
) {
    public DadosListagemPadeiro(Padeiro padeiro){
        this(padeiro.getId(), padeiro.getNome(),padeiro.getEmail(), padeiro.getTelefone(), padeiro.getEspecialidade());
    }
}
