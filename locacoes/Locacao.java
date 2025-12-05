package locacoes;

import filmes.Filme;
import java.util.ArrayList;
import java.util.Date;

public class Locacao {
    private Date dataLocacao;
    private ArrayList<Filme> listaFilmes;
    private double valorTotalApagar = 0;

    public Locacao(Date dataLocacao) {
        this.dataLocacao = dataLocacao;
        this.listaFilmes = new ArrayList<>();
    }

    public void addFilme(Filme filme) {
        listaFilmes.add(filme);
        valorTotalApagar += filme.getValorLocacao();
    }

    public Date getDataLocacao() { return dataLocacao; }
    public ArrayList<Filme> getListaFilmes() { return listaFilmes; }
    public double getValorTotalApagar() { return valorTotalApagar; }
}
