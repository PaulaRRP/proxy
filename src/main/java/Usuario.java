public class Usuario {
    private String nome;
    private Integer idade;
    private boolean assinaturaAtiva;

    public Usuario(String nome, Integer idade, boolean assinaturaAtiva) {
        this.nome = nome;
        this.idade = idade;
        this.assinaturaAtiva = assinaturaAtiva;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public boolean isAssinaturaAtiva() {
        return assinaturaAtiva;
    }

    public void setAssinaturaAtiva(boolean assinaturaAtiva) {
        this.assinaturaAtiva = assinaturaAtiva;
    }
}