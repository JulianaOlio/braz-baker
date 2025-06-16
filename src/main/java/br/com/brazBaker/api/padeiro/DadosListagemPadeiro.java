package br.com.brazBaker.api.padeiro;

public record DadosListagemPadeiro(
        String nome,
        String email,
        Especialidade especialidade
) {
    public DadosListagemPadeiro(Padeiro padeiro){
        this(padeiro.getNome(),padeiro.getEmail(),padeiro.getEspecialidade());
    }
}
