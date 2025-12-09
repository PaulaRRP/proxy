import java.util.List;

public interface IConteudo {
    List<String> obterInformacoesBasicas();
    String reproduzir(Usuario usuario);
}