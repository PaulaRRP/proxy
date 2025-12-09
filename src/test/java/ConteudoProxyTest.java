import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class ConteudoProxyTest {

    @BeforeEach
    void setUp() {
        BD.addConteudo(new Conteudo(1, "O Senhor dos Anéis", "Fantasia", 12,
                "https://streaming.com/lotr", 180));
        BD.addConteudo(new Conteudo(2, "John Wick", "Ação", 18,
                "https://streaming.com/johnwick", 120));
        BD.addConteudo(new Conteudo(3, "Frozen", "Animação", 0,
                "https://streaming.com/frozen", 90));
        BD.addConteudo(new Conteudo(4, "Vingadores", "Ação", 14,
                "https://streaming.com/avengers", 150));
    }

    @Test
    void deveRetornarInformacoesBasicasConteudo() {
        ConteudoProxy conteudo = new ConteudoProxy(3);
        assertEquals(
                Arrays.asList("Frozen", "Animação", "90 minutos", "Classificação: 0 anos"),
                conteudo.obterInformacoesBasicas()
        );
    }

    @Test
    void deveReproduzirConteudoParaUsuarioComIdadeEAssinaturaValidas() {
        Usuario usuario = new Usuario("Carlos", 25, true);
        ConteudoProxy conteudo = new ConteudoProxy(2);

        assertEquals("Reproduzindo: https://streaming.com/johnwick",
                conteudo.reproduzir(usuario));
    }

    @Test
    void deveReproduzirConteudoLivreParaCrianca() {
        Usuario crianca = new Usuario("Maria", 8, true);
        ConteudoProxy conteudo = new ConteudoProxy(3);

        assertEquals("Reproduzindo: https://streaming.com/frozen",
                conteudo.reproduzir(crianca));
    }

    @Test
    void deveReproduzirConteudoParaAdolescenteComIdadeSuficiente() {
        Usuario adolescente = new Usuario("João", 15, true);
        ConteudoProxy conteudo = new ConteudoProxy(1);

        assertEquals("Reproduzindo: https://streaming.com/lotr",
                conteudo.reproduzir(adolescente));
    }

    @Test
    void deveRetornarExcecaoQuandoUsuarioNaoPossuiIdadeMinima() {
        try {
            Usuario crianca = new Usuario("Pedro", 10, true);
            ConteudoProxy conteudo = new ConteudoProxy(2);
            conteudo.reproduzir(crianca);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Usuário não possui idade mínima para assistir este conteúdo. " +
                    "Necessário: 18 anos", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoQuandoAdolescenteTentaAssistirConteudoAdulto() {
        try {
            Usuario adolescente = new Usuario("Ana", 16, true);
            ConteudoProxy conteudo = new ConteudoProxy(2);
            conteudo.reproduzir(adolescente);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Usuário não possui idade mínima para assistir este conteúdo. " +
                    "Necessário: 18 anos", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoQuandoUsuarioNaoPossuiAssinaturaAtiva() {
        try {
            Usuario semAssinatura = new Usuario("Lucas", 30, false);
            ConteudoProxy conteudo = new ConteudoProxy(3);
            conteudo.reproduzir(semAssinatura);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Usuário não possui assinatura ativa para reproduzir conteúdo",
                    e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoQuandoCriancaSemAssinaturaTentaAssistir() {
        try {
            Usuario criancaSemAssinatura = new Usuario("Beatriz", 7, false);
            ConteudoProxy conteudo = new ConteudoProxy(3);
            conteudo.reproduzir(criancaSemAssinatura);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Usuário não possui assinatura ativa para reproduzir conteúdo",
                    e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoQuandoAdultoSemAssinaturaTentaAssistir() {
        try {
            Usuario adultoSemAssinatura = new Usuario("Ricardo", 40, false);
            ConteudoProxy conteudo = new ConteudoProxy(2);
            conteudo.reproduzir(adultoSemAssinatura);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Usuário não possui assinatura ativa para reproduzir conteúdo",
                    e.getMessage());
        }
    }

    @Test
    void deveReproduzirConteudoClassificacao14ParaUsuarioCom14Anos() {
        Usuario usuario14Anos = new Usuario("Camila", 14, true);
        ConteudoProxy conteudo = new ConteudoProxy(4);

        assertEquals("Reproduzindo: https://streaming.com/avengers",
                conteudo.reproduzir(usuario14Anos));
    }

    @Test
    void deveRetornarExcecaoQuandoUsuarioCom13AnosTentaAssistirConteudo14() {
        try {
            Usuario usuario13Anos = new Usuario("Felipe", 13, true);
            ConteudoProxy conteudo = new ConteudoProxy(4);
            conteudo.reproduzir(usuario13Anos);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Usuário não possui idade mínima para assistir este conteúdo. " +
                    "Necessário: 14 anos", e.getMessage());
        }
    }
}