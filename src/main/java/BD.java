import java.util.HashMap;
import java.util.Map;

public class BD {
    private static Map<Integer, Conteudo> conteudos = new HashMap<>();

    public static Conteudo getConteudo(Integer id) {
        return conteudos.get(id);
    }

    public static void addConteudo(Conteudo conteudo) {
        conteudos.put(conteudo.getId(), conteudo);
    }
}