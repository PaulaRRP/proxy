import java.util.Arrays;
import java.util.List;

public class Conteudo implements IConteudo {
    private Integer id;
    private String titulo;
    private String genero;
    private Integer classificacaoEtaria;
    private String urlVideo;
    private Integer duracaoMinutos;

    public Conteudo(Integer id) {
        this.id = id;
        System.out.println("Carregando conteúdo do banco de dados...");
        Conteudo objeto = BD.getConteudo(id);
        this.titulo = objeto.titulo;
        this.genero = objeto.genero;
        this.classificacaoEtaria = objeto.classificacaoEtaria;
        this.urlVideo = objeto.urlVideo;
        this.duracaoMinutos = objeto.duracaoMinutos;
    }

    public Conteudo(Integer id, String titulo, String genero,
                    Integer classificacaoEtaria, String urlVideo, Integer duracaoMinutos) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.classificacaoEtaria = classificacaoEtaria;
        this.urlVideo = urlVideo;
        this.duracaoMinutos = duracaoMinutos;
    }

    public Integer getId() {
        return id;
    }

    public Integer getClassificacaoEtaria() {
        return classificacaoEtaria;
    }

    @Override
    public List<String> obterInformacoesBasicas() {
        return Arrays.asList(
                this.titulo,
                this.genero,
                this.duracaoMinutos + " minutos",
                "Classificação: " + this.classificacaoEtaria + " anos"
        );
    }

    @Override
    public String reproduzir(Usuario usuario) {
        System.out.println("Iniciando streaming do vídeo...");
        return "Reproduzindo: " + this.urlVideo;
    }
}