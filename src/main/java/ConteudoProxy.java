import java.util.List;

public class ConteudoProxy implements IConteudo {
    private Conteudo conteudo;
    private Integer id;

    public ConteudoProxy(Integer id) {
        this.id = id;
    }

    @Override
    public List<String> obterInformacoesBasicas() {
        if (this.conteudo == null) {
            this.conteudo = new Conteudo(this.id);
        }
        return this.conteudo.obterInformacoesBasicas();
    }

    @Override
    public String reproduzir(Usuario usuario) {
        if (this.conteudo == null) {
            this.conteudo = new Conteudo(this.id);
        }

        if (usuario.getIdade() < this.conteudo.getClassificacaoEtaria()) {
            throw new IllegalArgumentException(
                    "Usuário não possui idade mínima para assistir este conteúdo. " +
                            "Necessário: " + this.conteudo.getClassificacaoEtaria() + " anos"
            );
        }

        if (!usuario.isAssinaturaAtiva()) {
            throw new IllegalArgumentException(
                    "Usuário não possui assinatura ativa para reproduzir conteúdo"
            );
        }

        return this.conteudo.reproduzir(usuario);
    }
}