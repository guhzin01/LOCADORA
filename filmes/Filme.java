package filmes;

public class Filme {
    private String nome;
    private double valorLocacao;

    public Filme(String nome, double valorLocacao) {
        this.nome = nome;
        this.valorLocacao = valorLocacao;
    }

    public String getNome() { return nome; }
    public double getValorLocacao() { return valorLocacao; }
}
